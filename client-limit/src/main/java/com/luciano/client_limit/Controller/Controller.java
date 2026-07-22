package com.luciano.client_limit.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.luciano.client_limit.configuration.LimitsConfiguration;
import com.luciano.client_limit.entity.Limits;

@RestController
@RequestMapping("/limits")
public class Controller {

  @Autowired
  private LimitsConfiguration limitsConfiguration;

  @GetMapping("/limits")
  public ResponseEntity<EntityModel<Limits>> getLimits() {

    Limits limits = new Limits(limitsConfiguration.getInferior(), limitsConfiguration.getSuperior());

    EntityModel<Limits> model = EntityModel.of(limits, linkTo(methodOn(Controller.class).getLimits()).withSelfRel());

    return ResponseEntity.ok(model);

  }

}
