// SPDX-License-Identifier: MIT
pragma solidity ^0.8.28;

contract HealthLedger {
    struct Record {
        string ipfsHash;
        uint256 timestamp;
    }

    mapping(address => Record[]) private records;

    event RecordAdded(address indexed patient, string ipfsHash, uint256 timestamp);

    function addRecord(string memory _ipfsHash) public {
        records[msg.sender].push(Record(_ipfsHash, block.timestamp));
        emit RecordAdded(msg.sender, _ipfsHash, block.timestamp);
    }

    function getRecords(address _patient) public view returns (Record[] memory) {
        return records[_patient];
    }
}
