export const api = {
  async get<T>(path: string): Promise<T> {
    const res = await fetch(path, {
      headers: { 'Content-Type': 'application/json' }
    })
    if (!res.ok) throw new Error(`HTTP ${res.status}`)
    return res.json() as Promise<T>
  }
}

