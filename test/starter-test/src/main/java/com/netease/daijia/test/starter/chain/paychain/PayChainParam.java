package com.netease.daijia.test.starter.chain.paychain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PayChainParam {
    String payId;
    int payAmount;
    String payName;
}
