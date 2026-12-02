
package com.sistemagestaodeencomendas.funcionario.entity.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CPF;

public record FuncionarioDTO(

        @JsonProperty(access = JsonProperty.Access.READ_ONLY)
        Long id,

        @NotBlank(message = "O nome é obrigatório")
        String nome,

        @NotBlank(message = "O CPF é obrigatório")
        @CPF(message = "O CPF informado é inválido")
        String cpf,

        @NotBlank(message = "O cargo é obrigatório")
        String cargo,

        @JsonProperty(access = JsonProperty.Access.READ_ONLY)
        Boolean ativo

) {
}
