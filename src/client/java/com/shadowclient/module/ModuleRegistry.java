package com.shadowclient.module;
import java.util.*;
public final class ModuleRegistry {
 private final List<Module> modules=new ArrayList<>();
 public void register(Module module){if(find(module.name()).isPresent())throw new IllegalArgumentException("Duplicate module: "+module.name());modules.add(module);}
 public List<Module> all(){return Collections.unmodifiableList(modules);}
 public List<Module> in(Category category){return modules.stream().filter(m->m.category()==category).toList();}
 public Optional<Module> find(String name){return modules.stream().filter(m->m.name().equalsIgnoreCase(name)).findFirst();}
}
