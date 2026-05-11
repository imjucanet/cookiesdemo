package cookiesdemo.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CookieController {

    @PostMapping("/login")
    public String login(HttpServletResponse response) {

        Cookie cookie = new Cookie("usuario", "Jucanet");

        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(3600);

        response.addCookie(cookie);

        return "Cookie creada correctamente";
    }

    @GetMapping("/perfil")
    public String perfil(HttpServletRequest request) {

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {

            for (Cookie cookie : cookies) {

                if (cookie.getName().equals("usuario")) {

                    return "Usuario autenticado: " + cookie.getValue();
                }
            }
        }

        return "No existe cookie";
    }
}