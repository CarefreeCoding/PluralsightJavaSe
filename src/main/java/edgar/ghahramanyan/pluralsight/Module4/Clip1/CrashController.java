package edgar.ghahramanyan.pluralsight.Module4.Clip1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CrashController {
    @GetMapping("/crash")
    public String triggerCrash() {
        // This exception message will eventually be parsed as a searchable JSON field
        throw new RuntimeException("Simulated production crash for logging demo");
    }
}
