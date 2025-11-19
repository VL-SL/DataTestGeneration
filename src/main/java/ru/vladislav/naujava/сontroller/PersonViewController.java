package ru.vladislav.naujava.сontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import ru.vladislav.naujava.entity.GeneratedPerson;
import ru.vladislav.naujava.exception.ResourceNotFoundException;
import ru.vladislav.naujava.repository.GeneratedPersonRepository;

import java.util.List;

@Controller
public class PersonViewController {

    private final GeneratedPersonRepository generatedPersonRepository;

    @Autowired
    public PersonViewController(GeneratedPersonRepository generatedPersonRepository) {
        this.generatedPersonRepository = generatedPersonRepository;
    }

    @GetMapping("/persons")
    public String getPersonsList(Model model) {
        try {
            List<GeneratedPerson> persons = (List<GeneratedPerson>) generatedPersonRepository.findAll();
            model.addAttribute("persons", persons);
            return "persons-list";
        } catch (Exception e) {
            model.addAttribute("error", "Ошибка при загрузке данных: " + e.getMessage());
            return "error";
        }
    }

    @GetMapping("/persons/{id}")
    public String getPersonById(@PathVariable Long id, Model model) {
        try {
            GeneratedPerson person = generatedPersonRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Человек с ID " + id + " не найден"));
            model.addAttribute("person", person);
            return "person-details";
        } catch (ResourceNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            return "not-found";
        } catch (Exception e) {
            model.addAttribute("error", "Ошибка при загрузке данных: " + e.getMessage());
            return "error";
        }
    }
}