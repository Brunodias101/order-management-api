package com.bruno.order_management_api.repository;

import com.bruno.order_management_api.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository  extends JpaRepository<Cliente,Long> {
}
