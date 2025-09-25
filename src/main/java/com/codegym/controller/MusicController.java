package com.codegym.controller;

import com.codegym.model.Music;
import com.codegym.service.impl.MusicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/music")
public class MusicController {
    @Autowired
    private MusicService musicService;

    @Value("${file-upload}")
    private String fileUpload;

    @GetMapping("")
    public ModelAndView index() {
        ModelAndView modelAndView = new ModelAndView("/index");
        modelAndView.addObject("musicList", musicService.findAll());
        return modelAndView;
    }

    @PostMapping("/validate")
    public ModelAndView checkValidation(@Validated @ModelAttribute Music music, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return new ModelAndView("/index");
        }
        musicService.save(music);
        ModelAndView modelAndView = new ModelAndView("/index");
        modelAndView.addObject("musicList", new Music());
        return modelAndView;
    }

    @GetMapping("/create")
    public ModelAndView showCreateForm() {
        ModelAndView modelAndView = new ModelAndView("/create");
        modelAndView.addObject("music", new Music());
        return modelAndView;
    }

    @PostMapping("/save")
    public ModelAndView saveMusic(@Validated @ModelAttribute Music music, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            ModelAndView modelAndView = new ModelAndView("/create");
            modelAndView.addObject("music", music);
            return modelAndView;
        }
        musicService.save(music);
        ModelAndView modelAndView = new ModelAndView("/index");
        modelAndView.addObject("musicList", musicService.findAll());
        modelAndView.addObject("message", "Bài hát đã được lưu thành công!");
        return modelAndView;
    }

    @GetMapping("/update/{id}")
    public ModelAndView showUpdateForm(@PathVariable Long id) {
        Music music = musicService.findById(id).orElse(null);
        ModelAndView modelAndView = new ModelAndView("/update");
        modelAndView.addObject("music", music);
        return modelAndView;
    }

    @PostMapping("/update")
    public ModelAndView updateMusic(@Validated @ModelAttribute Music music, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            ModelAndView modelAndView = new ModelAndView("/update");
            modelAndView.addObject("music", music);
            return modelAndView;
        }
        musicService.save(music);
        ModelAndView modelAndView = new ModelAndView("/index");
        modelAndView.addObject("musicList", musicService.findAll());
        modelAndView.addObject("message", "Cập nhật bài hát thành công!");
        return modelAndView;
    }

}
