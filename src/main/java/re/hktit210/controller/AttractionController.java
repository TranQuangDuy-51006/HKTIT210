package re.hktit210.controller;


import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import re.hktit210.dto.AttractionDTO;
import re.hktit210.model.Attraction;
import re.hktit210.service.AttractionService;


import java.io.File;
import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/")
public class AttractionController {

    @Autowired
    private AttractionService service;

    @GetMapping
    public String home(Model model, @RequestParam(value = "keyword", required = false) String keyword) {

        List<Attraction> list;
        list = service.getAll();


        model.addAttribute("list", list);
        model.addAttribute("keyword", keyword);

        return "index";
    }

    @GetMapping("/add")
    public String showAdd(Model model) {
        model.addAttribute("attractionDTO", new AttractionDTO());
        return "form";
    }

    @GetMapping("/edit/{id}")
    public String showEdit(@PathVariable Long id, Model model) {

        Attraction a = service.findById(id);
        if (a == null) {
            return "redirect:/";
        }

        AttractionDTO dto = new AttractionDTO();
        BeanUtils.copyProperties(a, dto);

        model.addAttribute("attractionDTO", dto);
        return "form";
    }


    @PostMapping({"/add", "/edit"})
    public String save(@Valid @ModelAttribute("attractionDTO") AttractionDTO dto,
                       BindingResult result,
                       @RequestParam("file") MultipartFile file,
                       Model model) throws IOException {


        if (result.hasErrors()) {
            return "form";
        }


        String fileName = dto.getCoverImage();

        if (!file.isEmpty()) {
            fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

            String uploadDir = "uploads";
            File uploadFolder = new File(uploadDir);

            if (!uploadFolder.exists()) {
                uploadFolder.mkdirs();
            }

            file.transferTo(new File(uploadDir + "/" + fileName));
        }

        Attraction a = new Attraction();
        BeanUtils.copyProperties(dto, a);
        a.setCoverImage(fileName);

        service.save(a);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }
}