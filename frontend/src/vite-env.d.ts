/// <reference types="vite/client" />

interface Window {
  /** The stored accent colour, set by the desktop app before the page's scripts run; absent on the website. */
  readonly smartjpAccent?: string
}

declare module '*.vue' {
  import type { DefineComponent } from 'vue'
  const component: DefineComponent<object, object, unknown>
  export default component
}
