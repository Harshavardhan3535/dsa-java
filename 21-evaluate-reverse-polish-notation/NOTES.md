# 21 - Evaluate Reverse Polish Notation (LeetCode 150)

**Idea:** In this notation the operator comes after its two numbers. Use a stack of **numbers**.
- A number token: push it.
- An operator token: pop two numbers, compute, and push the **result** back. The result is all that is needed later.
- At the end, one number is left on the stack. That is the value of the expression.

**Order of the pops:** the first pop is the **right** operand and the second pop is the **left** one. It matters for `-` and `/`: the answer is `left - right` and `left / right`. For `4 13 5 /`, it is 13 / 5 = 2, not 5 / 13.

**Telling operators from numbers:** compare the whole token with `equals`. `"-11"` is a number that starts with `-`, so testing only the first character would be wrong. Numbers are converted with `Integer.parseInt(token)`.

**Division:** Java's `/` on two `int`s drops the fraction toward zero, which is what the problem asks for.

**Complexity:** O(n) time, O(n) space for the stack.

**Mistakes:**
- I thought the operators go onto the stack. The numbers go on the stack, and an operator tells me to use the top two.
- I put the number case in the `if` and the operator case in the `else`, which is the wrong way round, so the first number crashed on an empty stack.
- I used the array name `tokens` where I needed one `token`, and the array was named `token` in the header.
- I forgot to compute and push the result after popping two numbers.
- I did not think about the order of the two pops, which matters for `-` and `/`.
