package com.example.Szakdolgozat;

import com.example.Szakdolgozat.model.Termek;
import com.example.Szakdolgozat.service.FiokService;
import com.example.Szakdolgozat.service.TermekService;
import com.example.Szakdolgozat.service.ElerhetosegService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.Szakdolgozat.model.Kosar;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;

import java.util.List;

@Controller
public class WebController {

    private final TermekService termekService;
    private final FiokService fiokService;
    private final ElerhetosegService elerhetosegService;

    public WebController(TermekService termekService, FiokService fiokService, ElerhetosegService elerhetosegService) {
        this.termekService = termekService;
        this.fiokService = fiokService;
        this.elerhetosegService = elerhetosegService;
    }

    @GetMapping("/")
    public String kezdolap() {
        return "index";
    }

    @GetMapping("/termek")
    public String termekek(
            @RequestParam(required = false) String faj,
            @RequestParam(required = false) String kategoria,
            Model model) {

        List<Termek> szurtTermekek = termekService.getTermekekBySzuro(faj, kategoria);

        model.addAttribute("termekek", szurtTermekek);
        model.addAttribute("kivalasztottFaj", faj);
        model.addAttribute("kivalasztottKategoria", kategoria);

        return "termek";
    }

    @GetMapping("/fiok")
    public String fiok() {
        return "fiok";
    }

    @GetMapping("/regisztracio")
    public String regisztracioOldal() {
        return "regisztracio";
    }

    @PostMapping("/regisztracio")
    public String regisztracio(@RequestParam String email, @RequestParam String jelszo, Model model) {
        boolean sikeres = fiokService.regisztracio(email, jelszo);
        if (sikeres) {
            model.addAttribute("uzenet", "Sikeres regisztráció! Most már bejelentkezhetsz.");
            return "fiok";
        } else {
            model.addAttribute("hiba", "Ez az email cím már regisztrálva van!");
            return "regisztracio";
        }
    }

    @PostMapping("/bejelentkezes")
    public String bejelentkezes(@RequestParam String email, @RequestParam String jelszo, Model model) {
        boolean sikeres = fiokService.bejelentkezes(email, jelszo);
        if (sikeres) {
            return "redirect:/";
        } else {
            model.addAttribute("hiba", "Hibás email cím vagy jelszó!");
            return "fiok";
        }
    }

    @GetMapping("/elerhetoseg")
    public String elerhetoseg() {
        return "elerhetoseg";
    }

    @PostMapping("/elerhetoseg")
    public String uzenetKuldese(
            @RequestParam String teljesnev,
            @RequestParam String eleremail,
            @RequestParam String targy,
            @RequestParam String uzenet,
            Model model) {
        try {
            elerhetosegService.uzenetMentese(teljesnev, eleremail, targy, uzenet);
            model.addAttribute("uzenet", "Köszönjük megkeresését! Üzenetét sikeresen rögzítettük.");
        } catch (Exception e) {
            model.addAttribute("hiba", "Hiba történt az üzenet küldése során. Kérjük, próbálja újra!");
        }

        return "elerhetoseg";
    }
    @PostMapping("/kosar/hozzaad")
    public String kosarbaTesz(@RequestParam Long termekId, HttpSession session) {
        Termek termek = termekService.getTermekById(termekId);
        if (termek != null) {
            List<Kosar> kosar = (List<Kosar>) session.getAttribute("kosar");
            if (kosar == null) {
                kosar = new ArrayList<>();
            }

            boolean marBenneVan = false;
            for (Kosar elem : kosar) {
                if (elem.getTermek().getId().equals(termekId)) {
                    elem.setMennyiseg(elem.getMennyiseg() + 1);
                    marBenneVan = true;
                    break;
                }
            }

            if (!marBenneVan) {
                kosar.add(new Kosar(1, termek));
            }

            session.setAttribute("kosar", kosar);
        }
        return "redirect:/termek";
    }
    @GetMapping("/kosar")
    public String kosar(HttpSession session, Model model) {
        List<Kosar> kosar = (List<Kosar>) session.getAttribute("kosar");
        if (kosar == null) {
            kosar = new ArrayList<>();
        }
        double vegosszeg = 0;
        for (Kosar elem : kosar) {
            vegosszeg += elem.getOsszeg();
        }
        model.addAttribute("kosarElemek", kosar);
        model.addAttribute("vegosszeg", vegosszeg);
        return "kosar";
    }
    @PostMapping("/kosar/torol")
    public String kosarbolTorol(@RequestParam Long termekId, HttpSession session) {
        List<Kosar> kosar = (List<Kosar>) session.getAttribute("kosar");
        if (kosar != null) {
            kosar.removeIf(elem -> elem.getTermek().getId().equals(termekId));
            session.setAttribute("kosar", kosar);
        }
        return "redirect:/kosar";
    }
}