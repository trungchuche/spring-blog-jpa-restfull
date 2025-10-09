package com.codegym.springblogjpa.controller;

import com.codegym.springblogjpa.model.Blog;
import com.codegym.springblogjpa.model.Province;
import com.codegym.springblogjpa.service.IBlogService;
import com.codegym.springblogjpa.service.IProvinceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;


@Controller
@RequestMapping("/")
public class BlogController {
    @Autowired
    private IBlogService blogService;

    @Autowired
    private IProvinceService provinceService;

    @ModelAttribute("provinces")
    public Iterable<Province> listProvinces() {
        return provinceService.findAll();
    }

    @GetMapping("/page")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ModelAndView listPagedBlogs(@RequestParam("page") Optional<Integer> page) {
        int currentPage = page.orElse(0);
        Pageable pageable = PageRequest.of(currentPage, 3);
        Page<Blog> blogs = blogService.findAll(pageable);
        ModelAndView modelAndView = new ModelAndView("/customer/index");
        modelAndView.addObject("blogs", blogs);
        return modelAndView;
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ModelAndView listBlogsSearch(@RequestParam("search") Optional<String> search, Pageable pageable){
        Page<Blog> blogs;
        if(search.isPresent()){
            blogs = blogService.findAllByAuthorContaining(pageable, search.get());
        } else {
            blogs = blogService.findAll(pageable);
        }
        ModelAndView modelAndView = new ModelAndView("/customer/index");
        modelAndView.addObject("blogs", blogs);
        return modelAndView;
    }

    @GetMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ModelAndView createForm() {
        ModelAndView modelAndView = new ModelAndView("/customer/create");
        modelAndView.addObject("blog", new Blog());
        return modelAndView;
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String create(@ModelAttribute("blog") Blog blog,
                         RedirectAttributes redirectAttributes) {
        blog.setCreatedAt(java.time.LocalDateTime.now()); // Set ngày tạo khi thêm mới
        blogService.save(blog);
        redirectAttributes.addFlashAttribute("message", "Create new blog successfully");
        return "redirect:/blogs/page";
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasRole('ADMIN')")
    public ModelAndView editForm(@PathVariable Long id) {
        Optional<Blog> blog = blogService.findById(id);
        if (blog.isPresent()) {
            ModelAndView modelAndView = new ModelAndView("/customer/update");
            modelAndView.addObject("blog", blog.get());
            return modelAndView;
        } else {
            return new ModelAndView("/error_404");
        }
    }

    @PostMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String update(@ModelAttribute("blog") Blog blog,
                         RedirectAttributes redirect) {
        blogService.save(blog);
        redirect.addFlashAttribute("message", "Update blog successfully");
        return "redirect:/blogs/page";
    }

    @GetMapping("/{id}/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public ModelAndView showDeleteForm(@PathVariable Long id) {
        Optional<Blog> blog = blogService.findById(id);
        if (blog.isPresent()) {
            ModelAndView modelAndView = new ModelAndView("/customer/delete");
            modelAndView.addObject("blog", blog.get());
            return modelAndView;
        } else {
            return new ModelAndView("/error_404");
        }
    }

    @PostMapping("/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@ModelAttribute("blog") Blog blog, RedirectAttributes redirect) {
        blogService.remove(blog.getId());
        redirect.addFlashAttribute("message", "Delete blog successfully");
        return "redirect:/blogs/page";
    }

    @GetMapping("/{id}/view")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ModelAndView viewBlog(@PathVariable Long id) {
        Optional<Blog> blog = blogService.findById(id);
        if (blog.isPresent()) {
            ModelAndView modelAndView = new ModelAndView("/customer/view");
            modelAndView.addObject("blog", blog.get());
            return modelAndView;
        } else {
            return new ModelAndView("/error_404");
        }
    }

    @GetMapping("")
    public String redirectToPage() {
        return "redirect:/blogs/page";
    }

}
