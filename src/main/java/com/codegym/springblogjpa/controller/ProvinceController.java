package com.codegym.springblogjpa.controller;

import com.codegym.springblogjpa.model.Blog;
import com.codegym.springblogjpa.model.Province;
import com.codegym.springblogjpa.service.IBlogService;
import com.codegym.springblogjpa.service.IProvinceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/provinces")
public class ProvinceController {
    @Autowired
    private com.codegym.springblogjpa.service.IProvinceService provinceService;

    @Autowired
    private IBlogService blogService;

    @GetMapping
    public ModelAndView listProvinces(@RequestParam(value = "page", defaultValue = "0") int page) {
        int pageSize = 5; // Số lượng tỉnh/thành trên mỗi trang, bạn có thể thay đổi
        Pageable pageable = PageRequest.of(page, pageSize);
        Page<Province> provinces = provinceService.findAll(pageable);
        ModelAndView modelAndView = new ModelAndView("/province/list");
        modelAndView.addObject("provinces", provinces);
        return modelAndView;
    }

    @GetMapping("/create")
    public ModelAndView createForm(){
        ModelAndView modelAndView = new ModelAndView("/province/create");
        modelAndView.addObject("province",new Province());
        return modelAndView;
    }

    @PostMapping("/create")
    public String create(@ModelAttribute("province") Province province, RedirectAttributes redirectAttributes){
        provinceService.save(province);
        redirectAttributes.addFlashAttribute("message","Create new province successfully");
        return "redirect:/provinces";
    }

    @GetMapping("/update/{id}")
    public ModelAndView updateForm(@PathVariable Long id){
        Optional<Province> province = provinceService.findById(id);
        if(province.isPresent()){
            ModelAndView modelAndView = new ModelAndView("/province/update");
            modelAndView.addObject("province",province.get());
            return modelAndView;
        }else {
            return  new ModelAndView("/error_404");
        }
    }

    @GetMapping("/view-province/{id}")
    public ModelAndView viewProvince(@PathVariable Long id){
        Optional<com.codegym.springblogjpa.model.Province> provinceOptional = provinceService.findById(id);
        if(provinceOptional.isEmpty()){
            return new ModelAndView("/error_404");
        }
        Iterable<Blog> customers = blogService.findAllByProvince(provinceOptional.get());
        ModelAndView modelAndView = new ModelAndView("/province/list");
        modelAndView.addObject("customers",customers);
        return modelAndView;
    }


}