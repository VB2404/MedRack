import { buildModule } from "@nomicfoundation/hardhat-ignition/modules";

const HealthLedgerModule = buildModule("HealthLedgerModule", (m) => {
  const healthLedger = m.contract("HealthLedger"); // your Solidity contract
  return { healthLedger };
});

export default HealthLedgerModule;
