//package org.example.service;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.web3j.protocol.Web3j;
//import org.web3j.protocol.http.HttpService;
//import org.web3j.crypto.Credentials;
//import org.web3j.tx.gas.DefaultGasProvider;
//import org.web3j.protocol.core.methods.response.TransactionReceipt;
//import org.example.contracts.HealthLedger;
//
//@Service
//public class BlockchainService {
//
//    private final Web3j web3j;
//    private final Credentials credentials;
//    private HealthLedger contract;
//
//    public BlockchainService(
//            @Value("${eth.node.url}") String nodeUrl,
//            @Value("${eth.private.key}") String privateKey,
//            @Value("${eth.contract.address:}") String contractAddress
//    ) {
//        try {
//            // ✅ Disable ENS globally
//            System.setProperty("web3j.ens.disable", "true");
//
//            this.web3j = Web3j.build(new HttpService(nodeUrl));
//            this.credentials = Credentials.create(privateKey);
//
//            if (contractAddress != null && !contractAddress.isBlank()) {
//                this.contract = HealthLedger.load(
//                        contractAddress,
//                        web3j,
//                        credentials,
//                        new DefaultGasProvider()
//                );
//                System.out.println("✅ Connected to blockchain. Contract loaded at: " + contractAddress);
//            } else {
//                System.out.println("⚠️ No contract address configured. Call deployContract() first.");
//            }
//
//        } catch (Exception e) {
//            throw new RuntimeException("❌ Failed to initialize BlockchainService: " + e.getMessage(), e);
//        }
//    }
//
//    public String deployContract() throws Exception {
//        this.contract = HealthLedger.deploy(
//                web3j,
//                credentials,
//                new DefaultGasProvider()
//        ).send();
//
//        String contractAddress = contract.getContractAddress();
//        System.out.println("✅ Contract deployed at: " + contractAddress);
//        return contractAddress;
//    }
//
//    public String storeCid(String cid) throws Exception {
//        if (contract == null) {
//            throw new IllegalStateException("⚠️ Contract not loaded or deployed yet!");
//        }
//        TransactionReceipt receipt = contract.addRecord(cid).send();
//        return receipt.getTransactionHash();
//    }
//}
