# Root Cause Analysis (RCA) & API Logic Documentation

## 1. Overview of the `game-bid` API

The endpoint `https://zixisoft.com/matka-new/api/game-bid` is a **polymorphic POST API** used across Gali Disawar (and StarLine) games to place game bids. Instead of having separate endpoints for different game types (e.g., Left Digit, Right Digit, Double Digit), the application uses a single endpoint with **11 form-encoded parameters**, dynamically populating specific digit parameters based on the selected `marketType` while setting unused parameters to empty strings (`""`).

### Endpoint Specification
- **URL**: `https://zixisoft.com/matka-new/api/game-bid`
- **Constant**: `ApiConfiguration.gameBid` in [ApiConfiguration.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/data/remote/ApiConfiguration.java#L44)
- **HTTP Method**: `@POST` (`@FormUrlEncoded`)
- **Retrofit Definition**: [ApiService.java](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/data/remote/api/ApiService.java#L125-L137)

```java
@FormUrlEncoded
@POST(ApiConfiguration.gameBid)
Call<ApiResponseObject<Market>> gameBid(
    @Field("user_id") String user_id,
    @Field("game_id") String game_id,
    @Field("market_type") String market_type,
    @Field("single_digit") String single_digit,
    @Field("single_panna") String single_pana,
    @Field("double_panna") String double_pana,
    @Field("triple_panna") String triple_pana,
    @Field("left_digit") String left_digit,
    @Field("right_digit") String right_digit,
    @Field("double_digit") String double_digit,
    @Field("bid_point") String bid_point
);
```

---

## 2. Navigation & Call Flow from `GaliDisawarGamesActivity`

When the user enters [GaliDisawarGamesActivity](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/galidisawar/galidisawargames/view/GaliDisawarGamesActivity.java), `marketId` is passed via intent extras. The user can choose from **3 game modes**:

```
[GaliDisawarGamesActivity]
       │
       ├──► Clicks "Double Digit" (imageView6) ──► marketType = "double digit" ──┐
       │                                                                         │
       ├──► Clicks "Left Digit"   (imageView4) ──► marketType = "left digit"   ──┼──► [GaliDisawarGameDetailActivity]
       │                                                                         │          │
       └──► Clicks "Right Digit"  (imageView5) ──► marketType = "right digit"  ──┘          │
                                                                                            ▼
                                                                                   [StarLineGameViewModel]
                                                                                            │
                                                                                            ▼
                                                                                   [RemoteRepository]
                                                                                            │
                                                                                            ▼
                                                                                 [POST /api/game-bid]
```

### Code Snippet: Navigation in [GaliDisawarGamesActivity](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/galidisawar/galidisawargames/view/GaliDisawarGamesActivity.java#L99-L125)
```java
// 1. Double Digit Selection
viewBinding.imageView6.setOnClickListener(view -> {
    Intent intent = new Intent(activity, GaliDisawarGameDetailActivity.class);
    intent.putExtra("marketType", "double digit");
    intent.putExtra("marketId", marketId);
    startActivity(intent);
});

// 2. Left Digit Selection
viewBinding.imageView4.setOnClickListener(view -> {
    Intent intent = new Intent(activity, GaliDisawarGameDetailActivity.class);
    intent.putExtra("marketType", "left digit");
    intent.putExtra("marketId", marketId);
    startActivity(intent);
});

// 3. Right Digit Selection
viewBinding.imageView5.setOnClickListener(view -> {
    Intent intent = new Intent(activity, GaliDisawarGameDetailActivity.class);
    intent.putExtra("marketType", "right digit");
    intent.putExtra("marketId", marketId);
    startActivity(intent);
});
```

---

## 3. Analysis of the 3 API Call Types in `GaliDisawarGameDetailActivity`

When the user submits a bid via `updateMaterialButton` in [GaliDisawarGameDetailActivity](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/galidisawar/galidisawargamedetail/GaliDisawarGameDetailActivity.java#L208-L235), the code checks `validation()` and evaluates `marketType`.

### Condition 1: Left Digit Call (`marketType == "left digit"`)
- **Trigger**: User selected "Left Digit" option.
- **Input Constraint**: Input filter enforces maximum length of **1 character** ([Line 69](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/galidisawar/galidisawargamedetail/GaliDisawarGameDetailActivity.java#L69)).
- **Method Execution**:
  ```java
  viewModel.gameBid(sharedPreferencesHelper.getUserId(), marketId, marketType, "", "", "", "", bidDigit, "", "", bidPoint);
  ```
- **Payload Parameters**:
  - `market_type`: `"left digit"`
  - `left_digit`: `bidDigit` (1 digit, e.g. `"5"`)
  - `right_digit`, `double_digit`, `single_digit`, `single_panna`, `double_panna`, `triple_panna`: Sent as empty string `""`.

---

### Condition 2: Right Digit Call (`marketType == "right digit"`)
- **Trigger**: User selected "Right Digit" option.
- **Input Constraint**: Input filter enforces maximum length of **1 character** ([Line 71](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/galidisawar/galidisawargamedetail/GaliDisawarGameDetailActivity.java#L71)).
- **Method Execution**:
  ```java
  viewModel.gameBid(sharedPreferencesHelper.getUserId(), marketId, marketType, "", "", "", "", "", bidDigit, "", bidPoint);
  ```
- **Payload Parameters**:
  - `market_type`: `"right digit"`
  - `right_digit`: `bidDigit` (1 digit, e.g. `"7"`)
  - `left_digit`, `double_digit`, `single_digit`, `single_panna`, `double_panna`, `triple_panna`: Sent as empty string `""`.

---

### Condition 3: Double Digit Call (`marketType == "double digit"`)
- **Trigger**: User selected "Double Digit" option.
- **Input Constraint**: Input filter allows up to **2 characters** ([Line 73](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/galidisawar/galidisawargamedetail/GaliDisawarGameDetailActivity.java#L73)). Explicit length check `bidDigit.length() == 2` is enforced before sending ([Line 222](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/galidisawar/galidisawargamedetail/GaliDisawarGameDetailActivity.java#L222)). If length is not 2, error `"Please enter 2 value"` is shown.
- **Method Execution**:
  ```java
  viewModel.gameBid(sharedPreferencesHelper.getUserId(), marketId, marketType, "", "", "", "", "", "", bidDigit, bidPoint);
  ```
- **Payload Parameters**:
  - `market_type`: `"double digit"`
  - `double_digit`: `bidDigit` (2 digits, e.g. `"57"`)
  - `left_digit`, `right_digit`, `single_digit`, `single_panna`, `double_panna`, `triple_panna`: Sent as empty string `""`.

---

## 4. Parameter Comparison Matrix Across the 3 Managed Calls

| Form Field Parameter | Left Digit Call | Right Digit Call | Double Digit Call |
| :--- | :--- | :--- | :--- |
| `user_id` | User ID | User ID | User ID |
| `game_id` | `marketId` | `marketId` | `marketId` |
| `market_type` | `"left digit"` | `"right digit"` | `"double digit"` |
| `single_digit` | `""` | `""` | `""` |
| `single_panna` | `""` | `""` | `""` |
| `double_panna` | `""` | `""` | `""` |
| `triple_panna` | `""` | `""` | `""` |
| **`left_digit`** | **`bidDigit` (1 digit)** | `""` | `""` |
| **`right_digit`** | `""` | **`bidDigit` (1 digit)** | `""` |
| **`double_digit`** | `""` | `""` | **`bidDigit` (2 digits)** |
| `bid_point` | `bidPoint` | `bidPoint` | `bidPoint` |

---

## 5. Summary of Architecture & Data Processing Flow

1. **View Layer**: [GaliDisawarGamesActivity](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/galidisawar/galidisawargames/view/GaliDisawarGamesActivity.java) passes `marketType` and `marketId` to [GaliDisawarGameDetailActivity](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/galidisawar/galidisawargamedetail/GaliDisawarGameDetailActivity.java).
2. **Input Validation**: [GaliDisawarGameDetailActivity](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/fragment/galidisawar/galidisawargamedetail/GaliDisawarGameDetailActivity.java#L341-L360) ensures non-empty `bidDigit` and `bidPoint` fields and validates character counts (1 digit for left/right, 2 digits for double).
3. **ViewModel Layer**: [StarLineGameViewModel](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/ui/home/starline/starlinegamedetail/viewmodel/StarLineGameViewModel.java#L57-L85) invokes `remoteRepository.gameBid(...)`.
4. **Repository Layer**: [RemoteRepository](file:///Users/darshanpatoliya/Documents/projects/rkkalyan/RK%20KALYAN/app/src/main/java/com/rkkalyan/app/data/repository/RemoteRepository.java#L116-L130) delegates to `apiService.gameBid(...)`.
5. **Network Layer**: Retrofit serializes the parameters into a `@FormUrlEncoded` POST body sent to `https://zixisoft.com/matka-new/api/game-bid`.
