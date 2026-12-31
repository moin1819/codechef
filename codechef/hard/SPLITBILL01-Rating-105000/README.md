# SPLITBILL01 - Rating 105000

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

### Split Your Bill - 1

Welcome to the **Split Bill App** project!

This is a single-component project where you’ll build a small utility that helps people split their total bill amount, including tip, evenly among a group. You are already provided with a complete UI and styles — your task is to make the logic work behind the "Calculate" button.

 **Project Overview** 

In this project, your web page already contains:

- A fully designed **HTML form** with inputs for:
- Bill amount
- Tip percentage
- Number of people
- A working **CSS file** that styles the page
- A partially written JavaScript file with the `calculateSplit()` function Your job is to complete this function so that it correctly reads the inputs, performs the calculation, and displays the result.

 **Task: Implement `calculateSplit()` Function** 

You must implement the `calculateSplit()` function in `script.js` to:

- Read inputs from the DOM:
- `bill` (required, number)
- `tip` (optional, number, defaults to 0)
- `people` (required, number > 0)
- Validate inputs:
- If bill or people is missing, not a number, or people is `<= 0`, display: ```
Please enter valid inputs.

```
- If inputs are valid:
- Calculate tip amount: `(tip / 100) * bill`
- Calculate total: `bill + tip`
- Calculate per person: `total / people`
- Display: ```
Each person pays: ₹<amount rounded to 2 decimals>

```

The result must be displayed in the element with id `result`.

 **Expected Output** Case 1(Inputs: Bill = 1000, Tip = 10, People = 2):

```
Each person pays: ₹550.00

```

Case 2(Inputs: Bill = 800, Tip = 0, People = 4):

```
Each person pays: ₹200.00

```

Case 3(Inputs: Bill = 500, Tip = 5, People = 0):

```
Please enter valid inputs.

```

Case 4(Inputs: Bill = abc, Tip = 5, People = 2):

```
Please enter valid inputs.

```

Case 5(Inputs: People field is empty):

```
Please enter valid inputs.

```

 **Note:** The function is already triggered by the **"Calculate"** button in the HTML. You only need to complete the logic inside `script.js`.

Your solution will be automatically tested after submission. You can also click the **Run** button to manually verify your output.

## Solution

**Language:** JavaScript  
**Runtime:** 0.00 s  
**Memory:** 0  
**Submitted:** 2026-12-31T02:20:57.841Z  

```js
                                                            const total = bill + tipAmount;

                                                                                                        // Calculate amount per person
                                                                                                            const perPerson = total / people;

                                                                                                                // Display result                                                                                                                    result.textContent = "Each person pays: ₹" + perPerson.toFixed(2);
}

```

---

[View on CodeChef](https://www.codechef.com/problems/SPLITBILL01)