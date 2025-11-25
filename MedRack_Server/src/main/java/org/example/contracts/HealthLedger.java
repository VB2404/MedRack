//package org.example.contracts;
//
//import io.reactivex.Flowable;
//import java.math.BigInteger;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Collections;
//import java.util.List;
//import java.util.concurrent.Callable;
//import org.web3j.abi.EventEncoder;
//import org.web3j.abi.TypeReference;
//import org.web3j.abi.datatypes.Address;
//import org.web3j.abi.datatypes.DynamicArray;
//import org.web3j.abi.datatypes.Event;
//import org.web3j.abi.datatypes.Function;
//import org.web3j.abi.datatypes.Type;
//import org.web3j.abi.datatypes.Utf8String;
//import org.web3j.crypto.Credentials;
//import org.web3j.protocol.Web3j;
//import org.web3j.protocol.core.DefaultBlockParameter;
//import org.web3j.protocol.core.RemoteCall;
//import org.web3j.protocol.core.RemoteFunctionCall;
//import org.web3j.protocol.core.methods.request.EthFilter;
//import org.web3j.protocol.core.methods.response.BaseEventResponse;
//import org.web3j.protocol.core.methods.response.Log;
//import org.web3j.protocol.core.methods.response.TransactionReceipt;
//import org.web3j.tx.Contract;
//import org.web3j.tx.TransactionManager;
//import org.web3j.tx.gas.ContractGasProvider;
//
///**
// * <p>Auto generated code.
// * <p><strong>Do not modify!</strong>
// * <p>Please use the <a href="https://docs.web3j.io/command_line.html">web3j command line tools</a>,
// * or the org.web3j.codegen.SolidityFunctionWrapperGenerator in the
// * <a href="https://github.com/LFDT-web3j/web3j/tree/main/codegen">codegen module</a> to update.
// *
// * <p>Generated with web3j version 1.7.0.
// */
//@SuppressWarnings("rawtypes")
//public class HealthLedger extends Contract {
//    public static final String BINARY = "6080604052348015600e575f5ffd5b506105448061001c5f395ff3fe608060405234801561000f575f5ffd5b5060043610610034575f3560e01c8063a0076e8414610038578063d81aa8c414610061575b5f5ffd5b61004b610046366004610215565b610076565b6040516100589190610270565b60405180910390f35b61007461006f3660046102fb565b61017f565b005b6001600160a01b0381165f90815260208181526040808320805482518185028101850190935280835260609492939192909184015b82821015610174578382905f5260205f2090600202016040518060400160405290815f820180546100db906103ae565b80601f0160208091040260200160405190810160405280929190818152602001828054610107906103ae565b80156101525780601f1061012957610100808354040283529160200191610152565b820191905f5260205f20905b81548152906001019060200180831161013557829003601f168201915b50505050508152602001600182015481525050815260200190600101906100ab565b505050509050919050565b335f908152602081815260408083208151808301909252848252428284015280546001810182559084529190922082516002909202019081906101c29082610432565b50602082015181600101555050336001600160a01b03167f4b92a41aaac1d087148ec39a65a261cc6ac88ed7765dece5374bb3893fcfcf9e824260405161020a9291906104ed565b60405180910390a250565b5f60208284031215610225575f5ffd5b81356001600160a01b038116811461023b575f5ffd5b9392505050565b5f81518084528060208401602086015e5f602082860101526020601f19601f83011685010191505092915050565b5f602082016020835280845180835260408501915060408160051b8601019250602086015f5b828110156102db57603f1987860301845281518051604087526102bc6040880182610242565b6020928301519783019790975250938401939190910190600101610296565b50929695505050505050565b634e487b7160e01b5f52604160045260245ffd5b5f6020828403121561030b575f5ffd5b813567ffffffffffffffff811115610321575f5ffd5b8201601f81018413610331575f5ffd5b803567ffffffffffffffff81111561034b5761034b6102e7565b604051601f8201601f19908116603f0116810167ffffffffffffffff8111828210171561037a5761037a6102e7565b604052818152828201602001861015610391575f5ffd5b816020840160208301375f91810160200191909152949350505050565b600181811c908216806103c257607f821691505b6020821081036103e057634e487b7160e01b5f52602260045260245ffd5b50919050565b601f82111561042d57805f5260205f20601f840160051c8101602085101561040b5750805b601f840160051c820191505b8181101561042a575f8155600101610417565b50505b505050565b815167ffffffffffffffff81111561044c5761044c6102e7565b6104608161045a84546103ae565b846103e6565b6020601f821160018114610492575f831561047b5750848201515b5f19600385901b1c1916600184901b17845561042a565b5f84815260208120601f198516915b828110156104c157878501518255602094850194600190920191016104a1565b50848210156104de57868401515f19600387901b60f8161c191681555b50505050600190811b01905550565b604081525f6104ff6040830185610242565b9050826020830152939250505056fea2646970667358221220769326ab093b768f1be2d153747a3a93bff40981f86f2bcbccde2f959c5b70fa64736f6c634300081c0033";
//
//    private static String librariesLinkedBinary;
//
//    public static final String FUNC_ADDRECORD = "addRecord";
//
//    public static final String FUNC_GETRECORDS = "getRecords";
//
//    public static final Event RECORDADDED_EVENT = new Event("RecordAdded",
//            Arrays.<TypeReference<?>>asList(new TypeReference<Address>(true) {}, new TypeReference<Utf8String>() {}));
//    ;
//
//    @Deprecated
//    protected HealthLedger(String contractAddress, Web3j web3j, Credentials credentials,
//            BigInteger gasPrice, BigInteger gasLimit) {
//        super(BINARY, contractAddress, web3j, credentials, gasPrice, gasLimit);
//    }
//
//    public HealthLedger(String contractAddress, Web3j web3j, Credentials credentials,
//            ContractGasProvider contractGasProvider) {
//        super(BINARY, contractAddress, web3j, credentials, contractGasProvider);
//    }
//
//    @Deprecated
//    protected HealthLedger(String contractAddress, Web3j web3j,
//            TransactionManager transactionManager, BigInteger gasPrice, BigInteger gasLimit) {
//        super(BINARY, contractAddress, web3j, transactionManager, gasPrice, gasLimit);
//    }
//
//    protected HealthLedger(String contractAddress, Web3j web3j,
//            TransactionManager transactionManager, ContractGasProvider contractGasProvider) {
//        super(BINARY, contractAddress, web3j, transactionManager, contractGasProvider);
//    }
//
//    public RemoteFunctionCall<TransactionReceipt> addRecord(String cid) {
//        final Function function = new Function(
//                FUNC_ADDRECORD,
//                Arrays.<Type>asList(new org.web3j.abi.datatypes.Utf8String(cid)),
//                Collections.<TypeReference<?>>emptyList());
//        return executeRemoteCallTransaction(function);
//    }
//
//    public RemoteFunctionCall<List> getRecords(String user) {
//        final Function function = new Function(FUNC_GETRECORDS,
//                Arrays.<Type>asList(new org.web3j.abi.datatypes.Address(160, user)),
//                Arrays.<TypeReference<?>>asList(new TypeReference<DynamicArray<Utf8String>>() {}));
//        return new RemoteFunctionCall<List>(function,
//                new Callable<List>() {
//                    @Override
//                    @SuppressWarnings("unchecked")
//                    public List call() throws Exception {
//                        List<Type> result = (List<Type>) executeCallSingleValueReturn(function, List.class);
//                        return convertToNative(result);
//                    }
//                });
//    }
//
//    public static List<RecordAddedEventResponse> getRecordAddedEvents(
//            TransactionReceipt transactionReceipt) {
//        List<Contract.EventValuesWithLog> valueList = staticExtractEventParametersWithLog(RECORDADDED_EVENT, transactionReceipt);
//        ArrayList<RecordAddedEventResponse> responses = new ArrayList<RecordAddedEventResponse>(valueList.size());
//        for (Contract.EventValuesWithLog eventValues : valueList) {
//            RecordAddedEventResponse typedResponse = new RecordAddedEventResponse();
//            typedResponse.log = eventValues.getLog();
//            typedResponse.user = (String) eventValues.getIndexedValues().get(0).getValue();
//            typedResponse.cid = (String) eventValues.getNonIndexedValues().get(0).getValue();
//            responses.add(typedResponse);
//        }
//        return responses;
//    }
//
//    public static RecordAddedEventResponse getRecordAddedEventFromLog(Log log) {
//        Contract.EventValuesWithLog eventValues = staticExtractEventParametersWithLog(RECORDADDED_EVENT, log);
//        RecordAddedEventResponse typedResponse = new RecordAddedEventResponse();
//        typedResponse.log = log;
//        typedResponse.user = (String) eventValues.getIndexedValues().get(0).getValue();
//        typedResponse.cid = (String) eventValues.getNonIndexedValues().get(0).getValue();
//        return typedResponse;
//    }
//
//    public Flowable<RecordAddedEventResponse> recordAddedEventFlowable(EthFilter filter) {
//        return web3j.ethLogFlowable(filter).map(log -> getRecordAddedEventFromLog(log));
//    }
//
//    public Flowable<RecordAddedEventResponse> recordAddedEventFlowable(
//            DefaultBlockParameter startBlock, DefaultBlockParameter endBlock) {
//        EthFilter filter = new EthFilter(startBlock, endBlock, getContractAddress());
//        filter.addSingleTopic(EventEncoder.encode(RECORDADDED_EVENT));
//        return recordAddedEventFlowable(filter);
//    }
//
//    @Deprecated
//    public static HealthLedger load(String contractAddress, Web3j web3j, Credentials credentials,
//            BigInteger gasPrice, BigInteger gasLimit) {
//        return new HealthLedger(contractAddress, web3j, credentials, gasPrice, gasLimit);
//    }
//
//    @Deprecated
//    public static HealthLedger load(String contractAddress, Web3j web3j,
//            TransactionManager transactionManager, BigInteger gasPrice, BigInteger gasLimit) {
//        return new HealthLedger(contractAddress, web3j, transactionManager, gasPrice, gasLimit);
//    }
//
//    public static HealthLedger load(String contractAddress, Web3j web3j, Credentials credentials,
//            ContractGasProvider contractGasProvider) {
//        return new HealthLedger(contractAddress, web3j, credentials, contractGasProvider);
//    }
//
//    public static HealthLedger load(String contractAddress, Web3j web3j,
//            TransactionManager transactionManager, ContractGasProvider contractGasProvider) {
//        return new HealthLedger(contractAddress, web3j, transactionManager, contractGasProvider);
//    }
//
//    public static RemoteCall<HealthLedger> deploy(Web3j web3j, Credentials credentials,
//            ContractGasProvider contractGasProvider) {
//        return deployRemoteCall(HealthLedger.class, web3j, credentials, contractGasProvider, getDeploymentBinary(), "");
//    }
//
//    @Deprecated
//    public static RemoteCall<HealthLedger> deploy(Web3j web3j, Credentials credentials,
//            BigInteger gasPrice, BigInteger gasLimit) {
//        return deployRemoteCall(HealthLedger.class, web3j, credentials, gasPrice, gasLimit, getDeploymentBinary(), "");
//    }
//
//    public static RemoteCall<HealthLedger> deploy(Web3j web3j,
//            TransactionManager transactionManager, ContractGasProvider contractGasProvider) {
//        return deployRemoteCall(HealthLedger.class, web3j, transactionManager, contractGasProvider, getDeploymentBinary(), "");
//    }
//
//    @Deprecated
//    public static RemoteCall<HealthLedger> deploy(Web3j web3j,
//            TransactionManager transactionManager, BigInteger gasPrice, BigInteger gasLimit) {
//        return deployRemoteCall(HealthLedger.class, web3j, transactionManager, gasPrice, gasLimit, getDeploymentBinary(), "");
//    }
//
//
//
//    private static String getDeploymentBinary() {
//        if (librariesLinkedBinary != null) {
//            return librariesLinkedBinary;
//        } else {
//            return BINARY;
//        }
//    }
//
//    public static class RecordAddedEventResponse extends BaseEventResponse {
//        public String user;
//
//        public String cid;
//    }
//}
