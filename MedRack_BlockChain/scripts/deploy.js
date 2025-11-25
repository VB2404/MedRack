// scripts/deploy.js
const hre = require("hardhat");

async function main() {
  const HealthLedger = await hre.ethers.getContractFactory("HealthLedger");
  const healthLedger = await HealthLedger.deploy();

  await healthLedger.waitForDeployment();

  console.log("✅ HealthLedger deployed to:", await healthLedger.getAddress());
}

main()
  .then(() => process.exit(0))
  .catch((error) => {
    console.error(error);
    process.exit(1);
  });
