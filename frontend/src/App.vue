<template>
  <main style="padding: 2rem; font-family: system-ui, -apple-system, Segoe UI, Roboto, Helvetica, Arial">
    <h1>HRMS Frontend</h1>
    <p>Backend health:</p>
    <pre>{{ statusText }}</pre>
    <button @click="checkHealth">Check Health</button>

    <hr />

    <section>
      <h2>Organizations</h2>
      <button @click="loadOrgs">Load Organizations</button>
      <ul>
        <li v-for="o in orgs" :key="o.id">#{{ o.id }} - {{ o.name }}</li>
      </ul>
    </section>

    <section>
      <h2>Employees</h2>
      <button @click="loadEmployees">Load Employees</button>
      <ul>
        <li v-for="e in employees" :key="e.id">
          #{{ e.id }} - {{ e.firstName }} {{ e.lastName }} ({{ e.email }})
        </li>
      </ul>

      <h3>Create Employee</h3>
      <form @submit.prevent="createEmployee">
        <label>Org ID <input v-model.number="form.orgId" type="number" required /></label>
        <label>First <input v-model="form.firstName" required /></label>
        <label>Last <input v-model="form.lastName" required /></label>
        <label>Email <input v-model="form.email" required type="email" /></label>
        <label>Hire Date <input v-model="form.hireDate" required type="date" /></label>
        <label>Status <input v-model="form.status" required /></label>
        <button type="submit">Create</button>
      </form>
      <pre>{{ createResult }}</pre>
    </section>
  </main>
  
</template>

<script setup lang="ts">
import { ref } from 'vue'

const statusText = ref('Click to fetch /api/v1/health')
const orgs = ref<any[]>([])
const employees = ref<any[]>([])
const createResult = ref('')
const form = ref({ orgId: 1, firstName: '', lastName: '', email: '', hireDate: '', status: 'ACTIVE' })

async function checkHealth() {
  try {
    const res = await fetch('/api/v1/health')
    if (!res.ok) throw new Error(`HTTP ${res.status}`)
    const data = await res.json()
    statusText.value = JSON.stringify(data, null, 2)
  } catch (err: any) {
    statusText.value = `Error: ${err?.message ?? String(err)}`
  }
}

async function loadOrgs() {
  const res = await fetch('/api/v1/organizations')
  const data = await res.json()
  orgs.value = data.rows ?? []
}

async function loadEmployees() {
  const res = await fetch('/api/v1/employees')
  const data = await res.json()
  employees.value = data.rows ?? []
}

async function createEmployee() {
  try {
    const res = await fetch('/api/v1/employees', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(form.value)
    })
    if (!res.ok) throw new Error(`HTTP ${res.status}`)
    const data = await res.json()
    createResult.value = JSON.stringify(data, null, 2)
    await loadEmployees()
  } catch (e: any) {
    createResult.value = `Error: ${e?.message ?? String(e)}`
  }
}
</script>

<style scoped>
button { cursor: pointer; padding: 0.5rem 1rem; }
pre { background: #f6f8fa; padding: 1rem; border-radius: 6px; }
label { display:block; margin: 0.25rem 0; }
</style>
