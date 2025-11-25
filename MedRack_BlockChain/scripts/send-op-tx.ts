import { ethers } from "hardhat";

async function main() {
  const [sender] = await ethers.getSigners();
  console.log("Sending from:", sender.address);

  const tx = await sender.sendTransaction({
    to: sender.address,
    value: ethers.parseUnits("1", "wei"),
  });

  await tx.wait();
  console.log("✅ Transaction hash:", tx.hash);
}

main().catch((error) => {
  console.error(error);
  process.exitCode = 1;
});
