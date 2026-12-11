/**
 * Frontend REST & Benchmark API Client
 *
 * Why & Where it is used:
 *   Centralizes HTTP requests to the Spring Boot backend (proxied via Vite in local dev or configured via VITE_API_URL)
 *   and normalizes the JSON output produced by `benchmark-report.json`.
 *
 * Imports & Key Dependencies:
 *   - Native Fetch API with `credentials: 'include'` for JWT cookie transmission.
 *
 * Exports & Consumers:
 *   - health(), report(), getJson(), BASE.
 *   - Imported by App.jsx to monitor backend liveness and render microbenchmark metrics.
 *
 * Project Impact:
 *   Ensures resilient backend integration and gracefully normalizes varying benchmark JSON payload shapes.
 */

// Set VITE_API_URL (e.g. http://localhost:8080) when deployed separately from Vite proxy.
export const BASE = import.meta.env.VITE_API_URL || '';
export const getJson = (p) => fetch(BASE + p, { credentials: 'include' }).then((r) => { if (!r.ok) throw new Error(r.status); return r.json(); });
export const health = () => getJson('/api/public/health');
// Reads the file BenchmarkReportWriterTest writes into /public.
export const report = () =>
  fetch('/benchmark-report.json')
    .then((r) => (r.ok ? r.json() : []))
    .then((data) => {
      if (Array.isArray(data)) return data;
      if (data && Array.isArray(data.suites)) return data.suites;
      if (data && Array.isArray(data.tests)) return data.tests;
      if (data && typeof data === 'object') {
        if (data.metrics) {
          return Object.values(data.metrics);
        }
        return [data];
      }
      return [];
    })
    .catch(() => []);
