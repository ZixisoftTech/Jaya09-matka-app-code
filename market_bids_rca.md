# Root Cause & Architectural Analysis (RCA) – `MarketBids` API (`"Market-bids"`)

## Executive Summary

The API constant `public static final String MarketBids = "Market-bids";` defined in [ApiConfiguration.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/data/remote/ApiConfiguration.java#L33) binds to Retrofit endpoint `@POST(ApiConfiguration.MarketBids)` in [ApiService.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/data/remote/api/ApiService.java#L106-L121).

Instead of creating 7 separate backend APIs for each market game type, the application architecture relies on **1 unified, polymorphic API endpoint (`/Market-bids`)** accepting **14 form-data parameters**.

The backend differentiates the game type and extracts the bid using:
1. **`type`**: Tells the backend which game mode rules to apply.
2. **Specific bid payload fields**: Only the fields relevant to that specific game type are populated; all unused fields are sent as empty strings (`""`).

---

## Architectural Data Flow

```
ChooseMarketActivity
  ├── 1. SingleDigitActivity   ──> SingleDigitModel.marketBids() ──> RemoteRepository ──> ApiService.marketBids()
  ├── 2. DoubleDigitActivity   ──> SingleDigitModel.marketBids() ──> RemoteRepository ──> ApiService.marketBids()
  ├── 3. SinglePanaActivity     ──> SingleDigitModel.marketBids() ──> RemoteRepository ──> ApiService.marketBids()
  ├── 4. DoublePanaActivity     ──> SingleDigitModel.marketBids() ──> RemoteRepository ──> ApiService.marketBids()
  ├── 5. TriplePanaActivity     ──> SingleDigitModel.marketBids() ──> RemoteRepository ──> ApiService.marketBids()
  ├── 6. HalfSanGamActivity    ──> SingleDigitModel.marketBids() ──> RemoteRepository ──> ApiService.marketBids()
  └── 7. FullSanGamActivity    ──> SingleDigitModel.marketBids() ──> RemoteRepository ──> ApiService.marketBids()
```

All 7 activities share the exact same ViewModel ([SingleDigitModel.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/choosemarket/singledigit/viewmodel/SingleDigitModel.java#L57)), which proxies the 14 arguments to [RemoteRepository.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/data/repository/RemoteRepository.java#L97).

---

## The 14 API Contract Parameters

Defined in [ApiService.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/data/remote/api/ApiService.java#L106-L121):

```java
@FormUrlEncoded
@POST(ApiConfiguration.MarketBids)
Call<ApiResponseObject<Market>> marketBids(@Field("user_id") String user_id,
                                           @Field("market_id") String market_id,
                                           @Field("type") String type,
                                           @Field("session") String session,
                                           @Field("single_digit") String single_digit,
                                           @Field("double_digit") String double_digit,
                                           @Field("single_pana") String single_pana,
                                           @Field("double_pana") String double_pana,
                                           @Field("triple_pana") String triple_pana,
                                           @Field("open_pana") String open_pana,
                                           @Field("close_digit") String close_digit,
                                           @Field("close_pana") String close_pana,
                                           @Field("open_digit") String open_digit,
                                           @Field("bid_point") String bid_point);
```

---

## Screen-by-Screen UI & Field Mapping Analysis

### 1. Single Digit Screen (`SingleDigitActivity`)
* **File**: [SingleDigitActivity.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/choosemarket/singledigit/view/SingleDigitActivity.java#L191)
* **UI Controls**: Radio buttons for `"open"` or `"close"` session; EditText for 1 digit (`0-9`) and bid points.
* **Session Locking**: If market open status is `"0"`, Open session radio button is disabled (`setEnabled(false)`) and `"close"` is auto-selected.
* **Fields Passed**:
  * `type` = `"single digit"`
  * `session` = `radioSession` (`"open"` or `"close"`)
  * `single_digit` = `bidDigit`
  * `bid_point` = `bidPoint`
  * *All other 9 digit/pana fields = `""`*

### 2. Double Digit / Jodi Screen (`DoubleDigitActivity`)
* **File**: [DoubleDigitActivity.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/choosemarket/doubledigit/view/DoubleDigitActivity.java#L192)
* **UI Controls**: EditText for 2 digits (`00-99`) and bid points.
* **Menu Visibility**: Hidden from [ChooseMarketActivity](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/choosemarket/view/ChooseMarketActivity.java#L61) if market session is `"close"`.
* **Fields Passed**:
  * `type` = `"jodi digit"`
  * `session` = `""` *(Jodi spans both open & close, so session is empty)*
  * `double_digit` = `bidDigit`
  * `bid_point` = `bidPoint`
  * *All other 9 digit/pana fields = `""`*

### 3. Single Pana Screen (`SinglePanaActivity`)
* **File**: [SinglePanaActivity.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/choosemarket/singlepanna/view/SinglePanaActivity.java#L199)
* **UI Controls**: Radio buttons for session; EditText for 3-digit single panna and bid points.
* **Fields Passed**:
  * `type` = `"single panna"`
  * `session` = `radioSession` (`"open"` or `"close"`)
  * `single_pana` = `bidDigit`
  * `bid_point` = `bidPoint`
  * *All other 9 digit/pana fields = `""`*

### 4. Double Pana Screen (`DoublePanaActivity`)
* **File**: [DoublePanaActivity.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/choosemarket/doublepanna/view/DoublePanaActivity.java#L197)
* **UI Controls**: Radio buttons for session; EditText for 3-digit double panna and bid points.
* **Fields Passed**:
  * `type` = `"double panna"`
  * `session` = `radioSession` (`"open"` or `"close"`)
  * `double_pana` = `bidDigit`
  * `bid_point` = `bidPoint`
  * *All other 9 digit/pana fields = `""`*

### 5. Triple Pana Screen (`TriplePanaActivity`)
* **File**: [TriplePanaActivity.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/choosemarket/triplepanna/view/TriplePanaActivity.java#L195)
* **UI Controls**: Radio buttons for session; EditText for 3-digit triple panna (e.g., `000`, `111`) and bid points.
* **Fields Passed**:
  * `type` = `"tripal panna"` *(Note string spelling sent to API)*
  * `session` = `radioSession` (`"open"` or `"close"`)
  * `triple_pana` = `bidDigit`
  * `bid_point` = `bidPoint`
  * *All other 9 digit/pana fields = `""`*

### 6. Half Sangam Screen (`HalfSanGamActivity`)
* **File**: [HalfSanGamActivity.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/choosemarket/halfsangam/view/HalfSanGamActivity.java#L192-L210)
* **UI Controls & Dynamic Logic**: Pairs a 3-digit Pana with a 1-digit Single Digit.
  * If `session == "open"`: Pana goes to `open_pana`, Single Digit goes to `close_digit`.
  * If `session == "close"`: Pana goes to `close_pana`, Single Digit goes to `open_digit`.
* **Fields Passed**:
  * `type` = `"half sangam"`
  * `session` = `radioSession` (`"open"` or `"close"`)
  * `open_pana` = `openPana` (if open session, else `""`)
  * `close_digit` = `closeNumber` (if open session, else `""`)
  * `close_pana` = `closePana` (if close session, else `""`)
  * `open_digit` = `openNumber` (if close session, else `""`)
  * `bid_point` = `bidPoint`

### 7. Full Sangam Screen (`FullSanGamActivity`)
* **File**: [FullSanGamActivity.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/choosemarket/fullsangam/view/FullSanGamActivity.java#L196)
* **UI Controls**: EditText for 3-digit Open Pana and 3-digit Close Pana.
* **Fields Passed**:
  * `type` = `"full sangam"`
  * `session` = `""` *(Full Sangam covers both Open and Close Pana)*
  * `open_pana` = `openPana`
  * `close_pana` = `closePana`
  * `bid_point` = `bidPoint`
  * *All other parameters = `""`*

---

## Universal Parameter Comparison Matrix

| API Field Name | 1. Single Digit | 2. Double Digit (Jodi) | 3. Single Pana | 4. Double Pana | 5. Triple Pana | 6. Half Sangam | 7. Full Sangam |
|---|---|---|---|---|---|---|---|
| **`user_id`** | User ID | User ID | User ID | User ID | User ID | User ID | User ID |
| **`market_id`** | Market ID | Market ID | Market ID | Market ID | Market ID | Market ID | Market ID |
| **`type`** | `"single digit"` | `"jodi digit"` | `"single panna"` | `"double panna"` | `"tripal panna"` | `"half sangam"` | `"full sangam"` |
| **`session`** | `"open"` / `"close"` | `""` | `"open"` / `"close"` | `"open"` / `"close"` | `"open"` / `"close"` | `"open"` / `"close"` | `""` |
| **`single_digit`** | `bidDigit` (1d) | `""` | `""` | `""` | `""` | `""` | `""` |
| **`double_digit`** | `""` | `bidDigit` (2d) | `""` | `""` | `""` | `""` | `""` |
| **`single_pana`** | `""` | `""` | `bidDigit` (3d) | `""` | `""` | `""` | `""` |
| **`double_pana`** | `""` | `""` | `""` | `bidDigit` (3d) | `""` | `""` | `""` |
| **`triple_pana`** | `""` | `""` | `""` | `""` | `bidDigit` (3d) | `""` | `""` |
| **`open_pana`** | `""` | `""` | `""` | `""` | `""` | 3d (if open) | 3d |
| **`close_digit`** | `""` | `""` | `""` | `""` | `""` | 1d (if open) | `""` |
| **`close_pana`** | `""` | `""` | `""` | `""` | `""` | 3d (if close) | 3d |
| **`open_digit`** | `""` | `""` | `""` | `""` | `""` | 1d (if close) | `""` |
| **`bid_point`** | Amount | Amount | Amount | Amount | Amount | Amount | Amount |

---

## Critical Code Observations & Technical Gotchas

1. **String Literal Discrepancies**:
   * Triple Pana sends `type = "tripal panna"` (notice spelling: `tripal`).
   * Single & Double Pana send `type = "single panna"` and `"double panna"` (spelled `panna` with double 'n'), whereas API form keys are named `single_pana` and `double_pana` (single 'n').
   * *If backend validation rules are altered, these exact string values must be matched.*

2. **Post-Response UI Workflow**:
   * Upon API success, all activities clear input fields, display `"Success"` toast, update the user wallet balance via `viewModel.amount(...)`, and refresh the bid history list via `viewModel.history2(...)`.
