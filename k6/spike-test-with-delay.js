import http from "k6/http";
import { sleep } from "k6";

// read url from the environment variable
const testUrl = __ENV.URL || "https://test-api.k6.io";
const sybDelayInSeconds = __ENV.DELAY || 60;

export const options = {
  // Key configurations for spike in this section
  stages: [
    { duration: "2m", target: 2000 }, // fast ramp-up to a high point
    // No plateau
    { duration: "1m", target: 0 }, // quick ramp-down to 0 users
  ],
};

export default () => {
  sleep(sybDelayInSeconds);
  const urlRes = http.get(testUrl);
  sleep(1);
  // MORE STEPS
  // Add only the processes that will be on high demand
  // Step1
  // Step2
  // etc.
};
