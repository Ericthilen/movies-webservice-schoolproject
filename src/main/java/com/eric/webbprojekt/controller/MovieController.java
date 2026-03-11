package com.eric.webbprojekt.controller;

import com.eric.webbprojekt.Service.MovieService;
import com.eric.webbprojekt.dto.CreateMovieDTO;
import com.eric.webbprojekt.dto.MovieSearchDTO;
import com.eric.webbprojekt.dto.UpdateMovieDTO;
import com.eric.webbprojekt.entity.Genre;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public String list(@ModelAttribute("search") MovieSearchDTO search,
                       @PageableDefault(size = 10, sort = "title") Pageable pageable,
                       Model model) {
        model.addAttribute("moviesPage", movieService.getAll(search, pageable));
        model.addAttribute("genres", Genre.values());
        return "movies/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("movie", new CreateMovieDTO());
        model.addAttribute("genres", Genre.values());
        return "movies/create";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("movie") CreateMovieDTO dto,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("genres", Genre.values());
            return "movies/create";
        }
        movieService.create(dto);
        redirectAttributes.addFlashAttribute("successMessage", "Filmen har skapats!");
        return "redirect:/movies";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("movie", movieService.getUpdateDTOById(id));
        model.addAttribute("genres", Genre.values());
        model.addAttribute("id", id);
        return "movies/edit";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("movie") UpdateMovieDTO dto,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("genres", Genre.values());
            return "movies/edit";
        }
        movieService.update(id, dto);
        redirectAttributes.addFlashAttribute("successMessage", "Filmen har uppdaterats!");
        return "redirect:/movies";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        movieService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Filmen har tagits bort!");
        return "redirect:/movies";
    }
}
