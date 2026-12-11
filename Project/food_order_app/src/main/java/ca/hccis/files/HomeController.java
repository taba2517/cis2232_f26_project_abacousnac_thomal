package ca.hccis.files;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Handles navigation to the application's home page.
 */
@Controller
public class HomeController {

    /**
     * Displays the home page.
     *
     * @return the name of the home page template
     */
    @GetMapping("/")
    public String home() {
        return "index";
    }
}
