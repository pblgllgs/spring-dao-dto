package com.pblgllgs.daodto.presentation.dto;
/*
 *
 * @author pblgl
 * Created on 06-05-2024
 *
 */

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {
    private Long id;
    private String name;
    private String lastName;
    private String email;
    private byte age;
}
