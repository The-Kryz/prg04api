package br.edu.ifba.prg04api;

import br.edu.ifba.prg04api.dto.UsuarioRequestDTO;
import br.edu.ifba.prg04api.dto.UsuarioUpdateRequestDTO;
import br.edu.ifba.prg04api.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import java.lang.reflect.Method;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class UsuarioValidationAndTransactionTests {

    @Autowired
    private WebApplicationContext context;

    @Test
    void serviceWriteMethodsShouldBeTransactional() throws NoSuchMethodException {
        Method save = UsuarioService.class.getMethod("save", UsuarioRequestDTO.class);
        Method update = UsuarioService.class.getMethod("update", UsuarioUpdateRequestDTO.class);
        Method delete = UsuarioService.class.getMethod("delete", Long.class);

        Transactional saveTx = save.getAnnotation(Transactional.class);
        Transactional updateTx = update.getAnnotation(Transactional.class);
        Transactional deleteTx = delete.getAnnotation(Transactional.class);

        assertNotNull(saveTx, "save deve possuir @Transactional");
        assertFalse(saveTx.readOnly());
        assertNotNull(updateTx, "update deve possuir @Transactional");
        assertFalse(updateTx.readOnly());
        assertNotNull(deleteTx, "delete deve possuir @Transactional");
        assertFalse(deleteTx.readOnly());
    }

    @Test
    void postSaveWithInvalidFieldsReturns400WithFieldDetails() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(context).build();

        mockMvc.perform(post("/usuarios/save")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "nome": "",
                                  "email": "invalido"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("Erro de validação nos campos enviados"))
                .andExpect(jsonPath("$.path").value("/usuarios/save"))
                .andExpect(jsonPath("$.errors", hasSize(greaterThanOrEqualTo(2))))
                .andExpect(jsonPath("$.errors", hasItem(containsString("nome:"))))
                .andExpect(jsonPath("$.errors", hasItem(containsString("email:"))));
    }

    @Test
    void putUpdateWithInvalidIdAndShortNameReturns400WithFieldDetails() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(context).build();

        mockMvc.perform(put("/usuarios/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "id": -1,
                                  "nome": "A",
                                  "email": "valido@exemplo.com"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.errors", hasSize(2)))
                .andExpect(jsonPath("$.errors", hasItem(containsString("id:"))))
                .andExpect(jsonPath("$.errors", hasItem(containsString("nome:"))));
    }
}
