package projects.oauthdemo;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class controller {

    @GetMapping("/welcome")
    public Map<String,Object> greeting(@AuthenticationPrincipal OAuth2User user) {
        return user.getAttributes();
    }
}
