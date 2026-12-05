# Core Algorithmic Patterns & Java Templates

Quick-reference guide capturing the recurring algorithmic templates used across this repository.

---

## 1. Fixed-Size Sliding Window

**When to use:** Finding an optimal subarray/substring or matching a character distribution across every contiguous window of exact size `k`.

```java
int left = 0, right = 0;
// Window state (sum, count, or int[26] frequency array)

while (right < n) {
    // 1. Expand: add element at `right` to window state

    // 2. Hit target window size `k`
    if (right - left + 1 == k) {
        // Update best answer / check condition

        // 3. Slide: remove element at `left` from window state
        left++;
    }
    right++;
}
```

**Implemented in:** `FindAllAnagrams`, `MaxAverageSubarray`, `PermutationString`, `MinimumRecolors`, `MaxVowels`.

---

## 2. In-Place Read/Write Two Pointers

**When to use:** Filtering, deduplicating, or partitioning an array in $O(1)$ auxiliary space while preserving relative order.

```java
int write = 0;
for (int read = 0; read < nums.length; read++) {
    if (shouldKeep(nums[read])) {
        nums[write] = nums[read];
        write++;
    }
}
```

**Implemented in:** `MoveZeroes`, `RemoveDupeElements`.

---

## 3. Converging Two Pointers

**When to use:** Reversing sequences or validating symmetric properties (palindromes) from both ends inward.

```java
int left = 0, right = n - 1;
while (left < right) {
    // Skip non-qualifying elements if needed, then compare or swap
    left++;
    right--;
}
```

**Implemented in:** `ReverseString`, `Pallindrome`, `RotateImage` (row reversal step).

---

## 4. Fixed ASCII Frequency Array (`int[26]`)

**When to use:** Counting or comparing lowercase English letters (`'a'`–`'z'`) without `HashMap` autoboxing overhead.

```java
int[] freq = new int[26];
for (int i = 0; i < s.length(); i++) {
    freq[s.charAt(i) - 'a']++;
}
```

**Implemented in:** `FirstUniqueCharacter`, `ValidAnagram`, `FindAllAnagrams`, `PermutationString`.

---

## 5. Kadane's Algorithm (Running Subarray Sum)

**When to use:** Finding the maximum contiguous subarray sum in a single linear pass, including all-negative inputs.

```java
int currentSum = nums[0];
int maxSum = nums[0];

for (int i = 1; i < nums.length; i++) {
    currentSum = (currentSum < 0) ? nums[i] : currentSum + nums[i];
    maxSum = Math.max(maxSum, currentSum);
}
```

**Implemented in:** `MaximumSubarray`.