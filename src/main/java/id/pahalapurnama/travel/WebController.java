package id.pahalapurnama.travel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller public class WebController {
 @GetMapping("/") public String home(){ return "index"; }
 @PostMapping("/kirim-pesan") public String pesan(@RequestParam String nama,@RequestParam String email,@RequestParam String pesan,Model model){ model.addAttribute("sent",true); model.addAttribute("nama",nama); return "index"; }
}
