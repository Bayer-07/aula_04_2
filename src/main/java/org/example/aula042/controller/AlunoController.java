package org.example.aula042.controller;

import org.example.aula042.model.Aluno;
import org.example.aula042.service.AlunoService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/alunos")
public class AlunoController {
    private final AlunoService alunoService;
    public AlunoController(AlunoService alunoService){this.alunoService = alunoService;}

    @GetMapping
    public String listarAlunos(Model model) {
        model.addAttribute("alunos", alunoService.listarTodos());
        return "alunos/lista";
    }

    @GetMapping("/novo")
    public String novoAluno(Model model) {
        model.addAttribute("aluno", new Aluno());
        return "alunos/formulario";
    }

    @PostMapping("/salvar")
    public String salvarAluno(Aluno aluno, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "alunos/formulario";
        }
        if (aluno.getId() == null) {
            alunoService.salvar(aluno);
            redirectAttributes.addFlashAttribute("mensagem", "Aluno cadastrado com sucesso!");
        } else {
            alunoService.atualizar(aluno.getId(), aluno);
            redirectAttributes.addFlashAttribute("mensagem", "Aluno atualizado com sucesso!");
        }
        return "redirect:/alunos";
    }

    @GetMapping("/editar/{id}")
    public String editarAluno(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return alunoService.buscarPorID(id)
                .map(aluno -> {
                    model.addAttribute("aluno", aluno);
                    return "alunos/formulario";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("mensagem", "Aluno não encontrado!");
                    return "redirect:/alunos";
                });
    }

    @PostMapping("/excluir/{id}")
    public String excluirAluno(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        alunoService.buscarPorID(id).ifPresentOrElse(
            aluno -> {
                alunoService.deletarPorId(id);
                redirectAttributes.addFlashAttribute("mensagem", "Aluno excluído com sucesso!");
            },
            () -> redirectAttributes.addFlashAttribute("mensagem", "Aluno não encontrado!")
        );
        return "redirect:/alunos";
    }

    @GetMapping("/buscar")
    public String buscarAlunoPorId(@RequestParam(name = "id", required = false) Long id, Model model, RedirectAttributes redirectAttributes) {
        if (id == null) {
            redirectAttributes.addFlashAttribute("mensagem", "Informe um ID para buscar.");
            return "redirect:/alunos";
        }
        return alunoService.buscarPorID(id)
                .map(aluno -> {
                    model.addAttribute("alunos", java.util.List.of(aluno));
                    return "alunos/lista";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("mensagem", "Aluno não encontrado!");
                    return "redirect:/alunos";
                });
    }

}
