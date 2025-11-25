import { expect } from "chai";
import { ethers } from "hardhat";

describe("HealthLedger", function () {
  it("Should deploy successfully", async function () {
    const HealthLedger = await ethers.getContractFactory("HealthLedger");
    const healthLedger = await HealthLedger.deploy();
    await healthLedger.waitForDeployment();

    expect(await healthLedger.getAddress()).to.properAddress;
  });
});
