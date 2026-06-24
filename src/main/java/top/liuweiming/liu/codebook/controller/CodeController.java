package top.liuweiming.liu.codebook.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import top.liuweiming.liu.codebook.entity.Code;
import top.liuweiming.liu.codebook.repository.CodeRepository;

import java.util.List;

/**
 * @author WyattLau
 */
@Controller
public class CodeController {
    @Autowired
    private CodeRepository codeRepository;

    @GetMapping("/")
    public String codeList(Model model) {
        List<Code> codeList = codeRepository.findAll(Sort.by("description"));
        model.addAttribute("codeList", codeList);
        return "index";
    }

    @GetMapping("/code/add")
    public String addCode(Model model) {
        Code defaultCode = new Code();
        defaultCode.setTwoFactor(false);
        model.addAttribute("mode", "add");
        model.addAttribute("code", defaultCode);
        return "detail";
    }

    @GetMapping("/code/edit/{id}")
    public String editCode(@PathVariable("id") Long id, Model model) {
        model.addAttribute("mode", "edit");
        model.addAttribute("code", codeRepository.findById(id).get());
        return "detail";
    }

    @PostMapping("/code/save")
    public String saveCode(Code code, RedirectAttributes attr) {
        codeRepository.save(code);
        attr.addFlashAttribute("msg", "保存成功");
        return "redirect:/";
    }

    @GetMapping("/code/delete/{id}")
    public String deleteCode(@PathVariable("id") Long id, RedirectAttributes attr) {
        codeRepository.deleteById(id);
        attr.addFlashAttribute("msg", "删除成功");
        return "redirect:/";
    }
}
