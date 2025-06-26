package com.netease.daijia.test.chain.paychain;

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
