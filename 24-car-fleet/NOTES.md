# Car Fleet (LeetCode 853)
Idea: time to arrive = (target - position) / speed, as a double. Sort cars by position, closest to target first. A car with time <= the fleet ahead merges into it. A car with a bigger time starts a new fleet. Answer = stack size.
Complexity: O(n log n) time (sort), O(n) space
Mistakes: checked method name (carFleet) and variable names against the declaration before submitting.
