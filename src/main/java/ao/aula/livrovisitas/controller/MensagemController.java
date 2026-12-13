package ao.aula.livrovisitas.controller;

import ao.aula.livrovisitas.model.Mensagem;
import ao.aula.livrovisitas.repository.MensagemRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MensagemController {

    private final MensagemRepository repository;

    public MensagemController(MensagemRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("mensagem", new Mensagem());   // objeto vazio
        model.addAttribute("mensagens", repository.findAllByOrderByDataDesc()); // lista
        return "index";
    }

    @PostMapping("/mensagens")
    public String gravar(@Valid @ModelAttribute("mensagem") Mensagem mensagem,
                         BindingResult resultado, Model model) {
        if (resultado.hasErrors()) {
            model.addAttribute("mensagens", repository.findAllByOrderByDataDesc());
            return "index";
        }
        repository.save(mensagem);
        return "redirect:/";
    }
}