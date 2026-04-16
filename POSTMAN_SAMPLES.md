# Postman Sample Requests — Math Agent

Base URL: `http://localhost:8080`

---

## Health Check

**GET** `http://localhost:8080/api/math/health`

No body required.

---

## Chat Endpoint

**POST** `http://localhost:8080/api/math/chat`

Headers:
```
Content-Type: application/json
```

> **Tip:** On your first request, omit `conversationId` (or leave it null).  
> Copy the `conversationId` from the response and include it in follow-up requests to keep the conversation going.

---

## Trigonometric Operations

### Sine
```json
{
  "message": "What is the sine of 45 degrees?",
  "conversationId": null
}
```

### Cosine
```json
{
  "message": "Give me the cosine of 60 degrees",
  "conversationId": null
}
```

### Tangent
```json
{
  "message": "Calculate the tangent of 30 degrees",
  "conversationId": null
}
```

### Arcsine (inverse sine)
```json
{
  "message": "What angle has a sine of 0.5? Give me the answer in degrees.",
  "conversationId": null
}
```

### Arccosine (inverse cosine)
```json
{
  "message": "Find the arccosine of 0.866",
  "conversationId": null
}
```

### Arctangent (inverse tangent)
```json
{
  "message": "What is the arctangent of 1?",
  "conversationId": null
}
```

---

## Logarithmic Operations

### Natural log (ln)
```json
{
  "message": "Calculate the natural logarithm of 20",
  "conversationId": null
}
```

### Base-10 log
```json
{
  "message": "What is the logarithm of 1000?",
  "conversationId": null
}
```

### Custom base log
```json
{
  "message": "What is the logarithm of 64 in base 2?",
  "conversationId": null
}
```

---

## Arithmetic Operations

### Addition
```json
{
  "message": "What is 1245.75 plus 398.25?",
  "conversationId": null
}
```

### Subtraction
```json
{
  "message": "Subtract 349 from 1024",
  "conversationId": null
}
```

### Multiplication
```json
{
  "message": "Multiply 56 by 73",
  "conversationId": null
}
```

### Division
```json
{
  "message": "Divide 2450 by 35",
  "conversationId": null
}
```

### Modulo
```json
{
  "message": "What is the remainder when 257 is divided by 17?",
  "conversationId": null
}
```

### Exponentiation
```json
{
  "message": "What is 2 raised to the power of 10?",
  "conversationId": null
}
```

---

## Statistical Operations

### Mean
```json
{
  "message": "What is the mean of these numbers: 12, 45, 7, 89, 34, 56, 23?",
  "conversationId": null
}
```

### Median
```json
{
  "message": "Find the median of these numbers: 4, 7, 2, 9, 1",
  "conversationId": null
}
```

### Mode
```json
{
  "message": "What is the mode of: 3, 7, 7, 2, 5, 7, 3, 1?",
  "conversationId": null
}
```

### Rank
```json
{
  "message": "What is the rank of 7 in this dataset: 3, 7, 1, 9, 5?",
  "conversationId": null
}
```

### Variance
```json
{
  "message": "Calculate the variance of: 10, 20, 30, 40, 50",
  "conversationId": null
}
```

### Standard Deviation
```json
{
  "message": "What is the standard deviation of: 10, 20, 30, 40, 50?",
  "conversationId": null
}
```

---

## Number Operations

### Square Root
```json
{
  "message": "What is the square root of 144?",
  "conversationId": null
}
```

### Absolute Value
```json
{
  "message": "What is the absolute value of -73.5?",
  "conversationId": null
}
```

### Floor
```json
{
  "message": "What is the floor of 9.87?",
  "conversationId": null
}
```

### Ceiling
```json
{
  "message": "Give me the ceiling of 4.12",
  "conversationId": null
}
```

### Round
```json
{
  "message": "Round 6.5 to the nearest integer",
  "conversationId": null
}
```

---

## Multi-Turn Conversation Example

Run these three requests in order, passing the `conversationId` returned from each response into the next.

**Turn 1** — start a new conversation:
```json
{
  "message": "What is the standard deviation of: 5, 10, 15, 20, 25?",
  "conversationId": null
}
```

**Turn 2** — continue (replace `<id-from-turn-1>` with the actual ID):
```json
{
  "message": "Now give me the variance of the same dataset",
  "conversationId": "<id-from-turn-1>"
}
```

**Turn 3** — continue:
```json
{
  "message": "And what is the mean?",
  "conversationId": "<id-from-turn-1>"
}
```

---

## Error Scenarios (Expected Failures)

### Division by zero → 422
```json
{
  "message": "Divide 100 by 0",
  "conversationId": null
}
```

### Log of a negative number → 422
```json
{
  "message": "What is the natural log of -5?",
  "conversationId": null
}
```

### Square root of a negative number → 422
```json
{
  "message": "Calculate the square root of -16",
  "conversationId": null
}
```

### Blank message → 400
```json
{
  "message": "",
  "conversationId": null
}
```
