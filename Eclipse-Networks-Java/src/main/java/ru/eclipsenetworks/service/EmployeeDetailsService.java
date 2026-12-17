package ru.eclipsenetworks.service;

import ru.eclipsenetworks.repository.EmployeeRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class EmployeeDetailsService implements UserDetailsService {
    private final EmployeeRepository employees;
    public EmployeeDetailsService(EmployeeRepository employees){this.employees=employees;}
    @Override public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var e=employees.findByEmployeeCode(username).orElseThrow(()->new UsernameNotFoundException("Сотрудник не найден"));
        return User.withUsername(e.getEmployeeCode()).password(e.getPassword()).roles(e.getRole()).build();
    }
}
