package com.example.lab5.controller;

import com.example.lab5.entity.*;
import com.example.lab5.service.ApplicationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@Controller
public class ApplicationController
{
  private static final Set<String> computerFields = Set.of("id",
                                                           "computerModel",
                                                           "cpu",
                                                           "gpuModel",
                                                           "memoryCapacity",
                                                           "psuRating",
                                                           "price");
  
  private static final Set<String> cpuFields = Set.of("id",
                                                      "cpuModel",
                                                      "socket",
                                                      "coreCount",
                                                      "frequency",
                                                      "power");
  
  private static final Set<String> gpuFields = Set.of("id",
                                                      "gpuModel",
                                                      "shaderUnits",
                                                      "coreClock",
                                                      "memoryCapacity",
                                                      "power");
  
  private static final Set<String> psuFields = Set.of("id",
                                                      "psuModel",
                                                      "powerRating",
                                                      "efficiency",
                                                      "formFactor");
  
  private final ApplicationService service;
  
  public ApplicationController(ApplicationService service)
  {
    this.service = service;
  }
  
  @GetMapping("/")
  public String root()
  {
    return "redirect:/computers";
  }
  
  @GetMapping("/computers")
  public String computersMain(Model model)
  {
    model.addAttribute("activeTab", "computers");
    model.addAttribute("computers", service.computersList());
    model.addAttribute("cpus", service.cpusList());
    model.addAttribute("gpus", service.gpusList());
    model.addAttribute("psus", service.psusList());
    return "computers";
  }
  
  @GetMapping("/computers/sort/{field}")
  public String computersSort(@PathVariable("field") String field, Model model)
  {
    model.addAttribute("activeTab", "computers");
    model.addAttribute("computers", service.computersList(computerFields.contains(field) ? field : "id"));
    model.addAttribute("cpus", service.cpusList());
    model.addAttribute("gpus", service.gpusList());
    model.addAttribute("psus", service.psusList());
    return "computers";
  }
  
  @GetMapping("/computers/search")
  public String computersSearch(@RequestParam(value = "keyword", required = false) String keyword, Model model)
  {
    model.addAttribute("activeTab", "computers");
    model.addAttribute("computers", service.computersFilter(keyword));
    model.addAttribute("keyword", keyword);
    model.addAttribute("cpus", service.cpusList());
    model.addAttribute("gpus", service.gpusList());
    model.addAttribute("psus", service.psusList());
    return "computers";
  }
  
  @GetMapping("/computers/update/{id}")
  public String computerEdit(@PathVariable("id") int id, Model model)
  {
    model.addAttribute("computers", service.computersList());
    model.addAttribute("computer", service.computerFind(id));
    model.addAttribute("cpus", service.cpusList());
    model.addAttribute("gpus", service.gpusList());
    model.addAttribute("psus", service.psusList());
    return "computers";
  }
  
  @PostMapping("/computers")
  public String computerSave(@ModelAttribute("computer") Computer computer,
                             @RequestParam("cpuID") int cpuID,
                             @RequestParam("gpuID") int gpuID,
                             @RequestParam("psuID") int psuID)
  {
    service.computerSave(computer, service.cpuFind(cpuID), service.gpuFind(gpuID), service.psuFind(psuID));
    return "redirect:/computers";
  }
  
  @GetMapping("/computers/delete/{id}")
  public String computerDelete(@PathVariable int id)
  {
    service.computerDelete(id);
    return "redirect:/computers";
  }
  
  
  
  @GetMapping("/cpus")
  public String cpusMain(Model model)
  {
    model.addAttribute("activeTab", "cpus");
    model.addAttribute("cpus", service.cpusList());
    return "cpus";
  }
  
  @GetMapping("/cpus/sort/{field}")
  public String cpusSort(@PathVariable("field") String field, Model model)
  {
    model.addAttribute("activeTab", "cpus");
    model.addAttribute("cpus", service.cpusList(cpuFields.contains(field) ? field : "id"));
    return "cpus";
  }
  
  @GetMapping("/cpus/search")
  public String cpusSearch(@RequestParam(value = "keyword", required = false) String keyword, Model model)
  {
    model.addAttribute("activeTab", "cpus");
    model.addAttribute("cpus", service.cpusFilter(keyword));
    model.addAttribute("keyword", keyword);
    return "cpus";
  }
  
  @GetMapping("/cpus/update/{id}")
  public String cpuEdit(@PathVariable("id") int id, Model model)
  {
    model.addAttribute("cpus", service.cpusList());
    model.addAttribute("cpu", service.cpuFind(id));
    return "cpus";
  }
  
  @PostMapping("/cpus")
  public String cpuSave(@ModelAttribute("cpu") CPU cpu)
  {
    service.cpuSave(cpu);
    return "redirect:/cpus";
  }
  
  @GetMapping("/cpus/delete/{id}")
  public String cpuDelete(@PathVariable int id)
  {
    service.cpuDelete(id);
    return "redirect:/cpus";
  }
  
  
  
  @GetMapping("/gpus")
  public String gpusMain(Model model)
  {
    model.addAttribute("activeTab", "gpus");
    model.addAttribute("gpus", service.gpusList());
    return "gpus";
  }
  
  @GetMapping("/gpus/sort/{field}")
  public String gpusSort(@PathVariable("field") String field, Model model)
  {
    model.addAttribute("activeTab", "gpus");
    model.addAttribute("gpus", service.gpusList(gpuFields.contains(field) ? field : "id"));
    return "gpus";
  }
  
  @GetMapping("/gpus/search")
  public String gpusSearch(@RequestParam(value = "keyword", required = false) String keyword, Model model)
  {
    model.addAttribute("activeTab", "gpus");
    model.addAttribute("gpus", service.gpusFilter(keyword));
    model.addAttribute("keyword", keyword);
    return "gpus";
  }
  
  @GetMapping("/gpus/update/{id}")
  public String gpuEdit(@PathVariable("id") int id, Model model)
  {
    model.addAttribute("gpus", service.gpusList());
    model.addAttribute("gpu", service.gpuFind(id));
    return "gpus";
  }
  
  @PostMapping("/gpus")
  public String gpuSave(@ModelAttribute("gpu") GPU gpu)
  {
    service.gpuSave(gpu);
    return "redirect:/gpus";
  }
  
  @GetMapping("/gpus/delete/{id}")
  public String gpuDelete(@PathVariable int id)
  {
    service.gpuDelete(id);
    return "redirect:/gpus";
  }
  
  
  
  @GetMapping("/psus")
  public String psusMain(Model model)
  {
    model.addAttribute("activeTab", "psus");
    model.addAttribute("psus", service.psusList());
    return "psus";
  }
  
  @GetMapping("/psus/sort/{field}")
  public String psusSort(@PathVariable("field") String field, Model model)
  {
    model.addAttribute("activeTab", "psus");
    model.addAttribute("psus", service.psusList(psuFields.contains(field) ? field : "id"));
    return "psus";
  }
  
  @GetMapping("/psus/search")
  public String psusSearch(@RequestParam(value = "keyword", required = false) String keyword, Model model)
  {
    model.addAttribute("activeTab", "psus");
    model.addAttribute("psus", service.psusFilter(keyword));
    model.addAttribute("keyword", keyword);
    return "psus";
  }
  
  @GetMapping("/psus/update/{id}")
  public String psuEdit(@PathVariable("id") int id, Model model)
  {
    model.addAttribute("psus", service.psusList());
    model.addAttribute("psu", service.psuFind(id));
    return "psus";
  }
  
  @PostMapping("/psus")
  public String psuSave(@ModelAttribute("psu") PSU psu)
  {
    service.psuSave(psu);
    return "redirect:/psus";
  }
  
  @GetMapping("/psus/delete/{id}")
  public String psuDelete(@PathVariable int id)
  {
    service.psuDelete(id);
    return "redirect:/psus";
  }
}
