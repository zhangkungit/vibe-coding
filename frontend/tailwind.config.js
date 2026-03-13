/** @type {import('tailwindcss').Config} */
export default {
  content: ['./index.html', './src/**/*.{vue,js,ts,jsx,tsx}'],
  theme: {
    extend: {
      colors: {
        ink: '#16181d',
        mist: '#9aa4b2',
        accent: '#3b82f6',
        panel: '#f8fafc'
      },
      boxShadow: {
        card: '0 20px 50px rgba(15, 23, 42, 0.12)'
      }
    }
  },
  plugins: []
}
