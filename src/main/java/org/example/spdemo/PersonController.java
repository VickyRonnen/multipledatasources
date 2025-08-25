package org.example.spdemo;

import org.example.spdemo.primary.PersonRepository1;
import org.example.spdemo.secondary.PersonRepository2;
import org.example.spdemo.ternary.PersonRepository3;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/persons")
public class PersonController {

    public static final String PERSONS_ADD = "persons/add";
    public static final String REDIRECT_PERSONS = "redirect:/persons";
    public static final String PERSONS_EDIT = "persons/edit";
    public static final String DATABASE = "database";
    public static final String PRIMARY = "primary";
    public static final String SECONDARY = "secondary";
    public static final String TERNARY = "ternary";
    public static final String PERSON = "person";
    private final PersonRepository1 primaryRepository;

    private final PersonRepository2 secondaryRepository;
    private final PersonRepository3 ternaryRepository;

    public PersonController(PersonRepository1 primaryRepository, PersonRepository2 secondaryRepository, PersonRepository3 ternaryRepository) {
        this.primaryRepository = primaryRepository;
        this.secondaryRepository = secondaryRepository;
        this.ternaryRepository = ternaryRepository;
    }

    @GetMapping
    public String listPersons(Model model) {
        List<org.example.spdemo.primary.Person> primaryPersons = primaryRepository.findAll();
        List<org.example.spdemo.secondary.Person> secondaryPersons = secondaryRepository.findAll();
        List<org.example.spdemo.ternary.Person> ternaryPersons = ternaryRepository.findAll();

        model.addAttribute("primaryPersons", primaryPersons);
        model.addAttribute("secondaryPersons", secondaryPersons);
        model.addAttribute("ternaryPersons", ternaryPersons);
        return "persons/list";
    }

    @GetMapping("/add/primary")
    public String showAddPrimaryForm(Model model) {
        model.addAttribute("primaryPerson", new org.example.spdemo.primary.Person());
        model.addAttribute(DATABASE, PRIMARY);
        return PERSONS_ADD;
    }

    @GetMapping("/add/secondary")
    public String showAddSecondaryForm(Model model) {
        model.addAttribute("secondaryPerson", new org.example.spdemo.secondary.Person());
        model.addAttribute(DATABASE, SECONDARY);
        return PERSONS_ADD;
    }

    @GetMapping("/add/ternary")
    public String showAddTernaryForm(Model model) {
        model.addAttribute("ternaryPerson", new org.example.spdemo.ternary.Person());
        model.addAttribute(DATABASE, TERNARY);
        return PERSONS_ADD;
    }

    @PostMapping("/add/primary")
    public String addToPrimary(@ModelAttribute org.example.spdemo.primary.Person person) {
        primaryRepository.save(person);
        return REDIRECT_PERSONS;
    }

    @PostMapping("/add/secondary")
    public String addToSecondary(@ModelAttribute org.example.spdemo.secondary.Person person) {
        secondaryRepository.save(person);
        return REDIRECT_PERSONS;
    }

    @PostMapping("/add/ternary")
    public String addToTernary(@ModelAttribute org.example.spdemo.ternary.Person person) {
        ternaryRepository.save(person);
        return REDIRECT_PERSONS;
    }

    @GetMapping("/edit/primary/{id}")
    public String showEditPrimaryForm(@PathVariable String id, Model model) {
        Optional<org.example.spdemo.primary.Person> person = primaryRepository.findById(id);
        if (person.isPresent()) {
            model.addAttribute(PERSON, person.get());
            model.addAttribute(DATABASE, PRIMARY);
            return PERSONS_EDIT;
        }
        return REDIRECT_PERSONS;
    }

    @GetMapping("/edit/secondary/{id}")
    public String showEditSecondaryForm(@PathVariable String id, Model model) {
        Optional<org.example.spdemo.secondary.Person> person = secondaryRepository.findById(id);
        if (person.isPresent()) {
            model.addAttribute(PERSON, person.get());
            model.addAttribute(DATABASE, SECONDARY);
            return PERSONS_EDIT;
        }
        return REDIRECT_PERSONS;
    }

    @GetMapping("/edit/ternary/{id}")
    public String showEditTernaryForm(@PathVariable String id, Model model) {
        Optional<org.example.spdemo.ternary.Person> person = ternaryRepository.findById(id);
        if (person.isPresent()) {
            model.addAttribute(PERSON, person.get());
            model.addAttribute(DATABASE, TERNARY);
            return PERSONS_EDIT;
        }
        return REDIRECT_PERSONS;
    }

    @PostMapping("/edit/primary")
    public String updatePrimary(@ModelAttribute org.example.spdemo.primary.Person person) {
        primaryRepository.save(person);
        return REDIRECT_PERSONS;
    }

    @PostMapping("/edit/secondary")
    public String updateSecondary(@ModelAttribute org.example.spdemo.secondary.Person person) {
        secondaryRepository.save(person);
        return REDIRECT_PERSONS;
    }

    @PostMapping("/edit/ternary")
    public String updateTernary(@ModelAttribute org.example.spdemo.ternary.Person person) {
        ternaryRepository.save(person);
        return REDIRECT_PERSONS;
    }

    @GetMapping("/delete/primary/{id}")
    public String deletePrimary(@PathVariable String id) {
        primaryRepository.deleteById(id);
        return REDIRECT_PERSONS;
    }

    @GetMapping("/delete/secondary/{id}")
    public String deleteSecondary(@PathVariable String id) {
        secondaryRepository.deleteById(id);
        return REDIRECT_PERSONS;
    }

    @GetMapping("/delete/ternary/{id}")
    public String deleteTernary(@PathVariable String id) {
        ternaryRepository.deleteById(id);
        return REDIRECT_PERSONS;
    }

    @GetMapping("/procedures")
    public String showProcedures(Model model) {
        try {
            Integer primaryCount = primaryRepository.getPersonCount();
            Integer primaryCount2 = primaryRepository.getPersonCount2();
            Integer secondaryCount = secondaryRepository.getPersonCount();
            Integer secondaryCount2 = secondaryRepository.getPersonCount2();
            Integer ternaryCount = ternaryRepository.getPersonCount();
            Integer ternaryCount2 = ternaryRepository.getPersonCount2();

            model.addAttribute("primaryCount", primaryCount);
            model.addAttribute("primaryCount2", primaryCount2);
            model.addAttribute("secondaryCount", secondaryCount);
            model.addAttribute("secondaryCount2", secondaryCount2);
            model.addAttribute("ternaryCount", ternaryCount);
            model.addAttribute("ternaryCount2", ternaryCount2);
        } catch (Exception e) {
            model.addAttribute("error", "Error executing procedures: " + e.getMessage());
        }
        return "persons/procedures";

    }
}
