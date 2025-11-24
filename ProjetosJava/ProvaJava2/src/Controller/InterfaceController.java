/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import DTO.InterfaceDTO;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author User
 */
public abstract class InterfaceController {
    public abstract void save(InterfaceDTO interfaceDTO) throws SQLException;
    public abstract List<InterfaceDTO> readAll() throws SQLException;
}
