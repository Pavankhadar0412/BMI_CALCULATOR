package com.clinic.bmi.controller;

import com.clinic.bmi.dto.BmiRequestDTO;
import com.clinic.bmi.dto.BmiResponseDTO;
import com.clinic.bmi.service.BmiService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bmi")
@CrossOrigin(origins = "*")
public class BmiController {

    private final BmiService bmiService;

    public BmiController(BmiService bmiService) {
        this.bmiService = bmiService;
    }

    @GetMapping
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("BMI & Cardiometabolic Risk Classifier Backend is Running!");
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("BMI Classifier Service is Running.");
    }

    @GetMapping("/calculate")
    public ResponseEntity<String> getCalculateForm() {
        String html = "<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "    <title>BMI & Cardiometabolic Risk Classifier</title>\n" +
                "    <style>\n" +
                "        * { margin: 0; padding: 0; box-sizing: border-box; }\n" +
                "        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; display: flex; justify-content: center; align-items: center; padding: 20px; }\n" +
                "        .container { background: white; border-radius: 20px; box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3); padding: 40px; max-width: 500px; width: 100%; }\n" +
                "        h1 { color: #333; text-align: center; margin-bottom: 30px; font-size: 24px; }\n" +
                "        .form-group { margin-bottom: 20px; }\n" +
                "        label { display: block; margin-bottom: 8px; color: #555; font-weight: 500; }\n" +
                "        input, select { width: 100%; padding: 12px; border: 2px solid #e0e0e0; border-radius: 8px; font-size: 16px; transition: border-color 0.3s; }\n" +
                "        input:focus, select:focus { outline: none; border-color: #667eea; }\n" +
                "        button { width: 100%; padding: 14px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; border: none; border-radius: 8px; font-size: 16px; font-weight: 600; cursor: pointer; transition: transform 0.2s, box-shadow 0.2s; }\n" +
                "        button:hover { transform: translateY(-2px); box-shadow: 0 10px 20px rgba(102, 126, 234, 0.4); }\n" +
                "        button:active { transform: translateY(0); }\n" +
                "        .result { margin-top: 30px; padding: 20px; border-radius: 10px; display: none; }\n" +
                "        .result.success { background: #d4edda; border: 2px solid #c3e6cb; }\n" +
                "        .result.warning { background: #fff3cd; border: 2px solid #ffeaa7; }\n" +
                "        .result.danger { background: #f8d7da; border: 2px solid #f5c6cb; }\n" +
                "        .result h2 { margin-bottom: 15px; color: #333; }\n" +
                "        .result p { margin-bottom: 10px; color: #555; }\n" +
                "        .result .bmi-value { font-size: 32px; font-weight: bold; color: #667eea; }\n" +
                "        .result .category { font-size: 20px; font-weight: 600; margin-bottom: 15px; }\n" +
                "        .disclaimer { margin-top: 20px; padding: 15px; background: #f8f9fa; border-radius: 8px; font-size: 12px; color: #666; font-style: italic; }\n" +
                "        .error { background: #f8d7da; color: #721c24; padding: 15px; border-radius: 8px; margin-top: 20px; display: none; }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div class=\"container\">\n" +
                "        <h1>BMI & Cardiometabolic Risk Classifier</h1>\n" +
                "        <form id=\"bmiForm\">\n" +
                "            <div class=\"form-group\">\n" +
                "                <label for=\"heightCm\">Height (cm)</label>\n" +
                "                <input type=\"number\" id=\"heightCm\" name=\"heightCm\" required min=\"1\" step=\"0.1\" placeholder=\"e.g., 170\">\n" +
                "            </div>\n" +
                "            <div class=\"form-group\">\n" +
                "                <label for=\"weightKg\">Weight (kg)</label>\n" +
                "                <input type=\"number\" id=\"weightKg\" name=\"weightKg\" required min=\"1\" step=\"0.1\" placeholder=\"e.g., 70\">\n" +
                "            </div>\n" +
                "            <div class=\"form-group\">\n" +
                "                <label for=\"waistCm\">Waist Circumference (cm)</label>\n" +
                "                <input type=\"number\" id=\"waistCm\" name=\"waistCm\" required min=\"1\" step=\"0.1\" placeholder=\"e.g., 85\">\n" +
                "            </div>\n" +
                "            <div class=\"form-group\">\n" +
                "                <label for=\"population\">Population Type</label>\n" +
                "                <select id=\"population\" name=\"population\" required>\n" +
                "                    <option value=\"GENERAL\">General Population</option>\n" +
                "                    <option value=\"ASIAN\">Asian Population</option>\n" +
                "                </select>\n" +
                "            </div>\n" +
                "            <button type=\"submit\">Calculate BMI</button>\n" +
                "        </form>\n" +
                "        \n" +
                "        <div id=\"error\" class=\"error\"></div>\n" +
                "        \n" +
                "        <div id=\"result\" class=\"result\">\n" +
                "            <h2>Your Results</h2>\n" +
                "            <p>BMI: <span class=\"bmi-value\" id=\"bmiValue\"></span></p>\n" +
                "            <p class=\"category\">Category: <span id=\"bmiCategory\"></span></p>\n" +
                "            <p id=\"riskStatus\"></p>\n" +
                "            <p><strong>Recommendation:</strong> <span id=\"recommendation\"></span></p>\n" +
                "            <div class=\"disclaimer\">\n" +
                "                <strong>Disclaimer:</strong> <span id=\"disclaimer\"></span>\n" +
                "            </div>\n" +
                "        </div>\n" +
                "    </div>\n" +
                "    <script>\n" +
                "        document.getElementById('bmiForm').addEventListener('submit', async function(e) {\n" +
                "            e.preventDefault();\n" +
                "            const heightCm = parseFloat(document.getElementById('heightCm').value);\n" +
                "            const weightKg = parseFloat(document.getElementById('weightKg').value);\n" +
                "            const waistCm = parseFloat(document.getElementById('waistCm').value);\n" +
                "            const population = document.getElementById('population').value;\n" +
                "            const data = { heightCm, weightKg, waistCm, population };\n" +
                "            const errorDiv = document.getElementById('error');\n" +
                "            const resultDiv = document.getElementById('result');\n" +
                "            errorDiv.style.display = 'none';\n" +
                "            resultDiv.style.display = 'none';\n" +
                "            try {\n" +
                "                const response = await fetch('/api/bmi/calculate', {\n" +
                "                    method: 'POST',\n" +
                "                    headers: { 'Content-Type': 'application/json' },\n" +
                "                    body: JSON.stringify(data)\n" +
                "                });\n" +
                "                if (!response.ok) throw new Error('Failed to calculate BMI');\n" +
                "                const result = await response.json();\n" +
                "                document.getElementById('bmiValue').textContent = result.bmi.toFixed(1);\n" +
                "                document.getElementById('bmiCategory').textContent = result.bmiCategory;\n" +
                "                document.getElementById('riskStatus').innerHTML = result.elevatedRisk \n" +
                "                    ? '<strong style=\"color: #dc3545;\">⚠️ Elevated Metabolic Risk Detected</strong>'\n" +
                "                    : '<strong style=\"color: #28a745;\">✅ No Elevated Risk</strong>';\n" +
                "                document.getElementById('recommendation').textContent = result.recommendation;\n" +
                "                document.getElementById('disclaimer').textContent = result.disclaimer;\n" +
                "                resultDiv.className = 'result';\n" +
                "                if (result.elevatedRisk) resultDiv.classList.add('danger');\n" +
                "                else if (result.bmiCategory === 'Obese' || result.bmiCategory === 'Overweight') resultDiv.classList.add('warning');\n" +
                "                else resultDiv.classList.add('success');\n" +
                "                resultDiv.style.display = 'block';\n" +
                "            } catch (error) {\n" +
                "                errorDiv.textContent = 'Error: ' + error.message;\n" +
                "                errorDiv.style.display = 'block';\n" +
                "            }\n" +
                "        });\n" +
                "    </script>\n" +
                "</body>\n" +
                "</html>";
        return ResponseEntity.ok()
                .header("Content-Type", "text/html")
                .body(html);
    }

    @PostMapping("/calculate")
    public ResponseEntity<?> calculate(@RequestBody BmiRequestDTO request) {
        try {
            BmiResponseDTO response = bmiService.calculateBmi(request);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while calculating BMI.");
        }
    }
}