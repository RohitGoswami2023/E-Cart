/**
 * Vite Build & Development Server Configuration
 *
 * Why & Where it is used:
 *   Configures Vite plugins (React + Tailwind CSS) and sets up the reverse proxy so that local
 *   frontend calls to `/api`, `/swagger-ui`, `/v3/api-docs`, and `/images` seamlessly route to Spring Boot on port 8080.
 *
 * Imports & Key Dependencies:
 *   - `@vitejs/plugin-react`, `@tailwindcss/vite`, `vite`.
 *
 * Exports & Consumers:
 *   - Consumed automatically by Vite CLI (`npm run dev`, `npm run build`).
 *
 * Project Impact:
 *   Eliminates local CORS friction and guarantees same-origin cookie transmission during development.
 */

import tailwindcss from '@tailwindcss/vite'
import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react(), tailwindcss()],
  server: {
    port: 5173,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
      '/swagger-ui': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
      '/v3/api-docs': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
      '/images': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
    },
  },
})
