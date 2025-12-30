package com.vbs.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.awt.image.AbstractMultiResolutionImage;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransferDto {
    String username;
    int id ;
    double amount;
}
