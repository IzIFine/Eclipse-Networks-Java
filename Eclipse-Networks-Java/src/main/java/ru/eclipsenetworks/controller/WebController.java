package ru.eclipsenetworks.controller;

import ru.eclipsenetworks.model.*;
import ru.eclipsenetworks.repository.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {
 private final EmployeeRepository employees; private final ScenarioRepository scenarios; private final TrainingResultRepository results;
 public WebController(EmployeeRepository e,ScenarioRepository s,TrainingResultRepository r){employees=e;scenarios=s;results=r;}
 @GetMapping("/") public String root(){return "redirect:/home.html";}
 @GetMapping("/employee-login") public String login(){return "login";}
 @GetMapping("/dashboard") public String dashboard(Authentication auth,Model model){
  Employee e=current(auth); model.addAttribute("employee",e); model.addAttribute("scenarios",scenarios.findAll());
  model.addAttribute("total",results.findByEmployeeOrderByCompletedAtDesc(e).size());model.addAttribute("correct",results.countByEmployeeAndCorrectTrue(e)); return "dashboard";
 }
 @GetMapping("/scenario/{id}") public String scenario(@PathVariable Long id,Model model){model.addAttribute("scenario",scenarios.findById(id).orElseThrow());return "scenario";}
 @PostMapping("/scenario/{id}/submit") public String submit(@PathVariable Long id,@RequestParam String answer,Authentication auth){
  Scenario s=scenarios.findById(id).orElseThrow(); if(!answer.matches("[ABC]")) return "redirect:/scenario/"+id;
  TrainingResult r=new TrainingResult();r.setEmployee(current(auth));r.setScenario(s);r.setSelectedOption(answer);r.setCorrect(answer.equals(s.getCorrectOption()));results.save(r);return "redirect:/result/"+r.getId();
 }
 @GetMapping("/result/{id}") public String result(@PathVariable Long id,Authentication auth,Model model){
  TrainingResult r=results.findById(id).orElseThrow(); if(!r.getEmployee().getEmployeeCode().equals(auth.getName())) throw new org.springframework.security.access.AccessDeniedException("Нет доступа"); model.addAttribute("result",r);return "result";
 }
 @GetMapping("/history") public String history(Authentication auth,Model model){model.addAttribute("results",results.findByEmployeeOrderByCompletedAtDesc(current(auth)));return "history";}
 private Employee current(Authentication auth){return employees.findByEmployeeCode(auth.getName()).orElseThrow();}
}
