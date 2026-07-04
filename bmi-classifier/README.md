# BMI & Cardiometabolic Risk Classifier (PS-07)

Simple Spring Boot REST API. No database, no frontend — test with Postman.

## Run it

```
mvn spring-boot:run
```

Server starts at `http://localhost:8080`

## Endpoint

`POST /api/bmi/calculate`

### Sample request (General population)
```json
{
  "heightCm": 170,
  "weightKg": 90,
  "waistCm": 105,
  "population": "GENERAL"
}
```

### Sample response
```json
{
  "bmi": 31.1,
  "bmiCategory": "Obese",
  "elevatedRisk": true,
  "recommendation": "Elevated metabolic risk detected. Recommend clinical consultation and further screening.",
  "disclaimer": "This is guidance based on BMI and waist circumference only, not a medical diagnosis. Please consult a physician for a full assessment."
}
```

### Sample request (Asian population)
```json
{
  "heightCm": 165,
  "weightKg": 65,
  "waistCm": 85,
  "population": "ASIAN"
}
```

### Health check
`GET /api/bmi/health` → returns a plain text confirmation the service is running.
