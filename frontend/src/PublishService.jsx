import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import api from "./api";

export default function PublishService() {
  const navigate = useNavigate();
  const account = JSON.parse(localStorage.getItem("laborlinkAccount") || "null");
  const [form, setForm] = useState({ title: "", category: "", description: "", startingPrice: "", location: account?.location || "" });
  const [message, setMessage] = useState("");
  const [saving, setSaving] = useState(false);

  if (!account || account.role !== "WORKER") {
    return <main className="empty-state"><h2>Worker profile required</h2><p>Create a worker profile before publishing a service.</p><Link className="button button-dark" to="/join?role=WORKER">Create worker profile</Link></main>;
  }

  function update(event) {
    setForm(current => ({ ...current, [event.target.name]: event.target.value }));
  }

  async function submit(event) {
    event.preventDefault();
    setSaving(true);
    setMessage("");
    try {
      await api.post("/listings", { ...form, workerId: account.id, startingPrice: Number(form.startingPrice) });
      setMessage("Your service is now listed on the LaborLink marketplace.");
      window.setTimeout(() => navigate("/"), 1200);
    } catch (error) {
      setMessage(error.response?.data?.detail || "We couldn't publish your service. Please check the details and try again.");
    } finally {
      setSaving(false);
    }
  }

  return <main className="publish-layout">
    <div><p className="eyebrow">WORKER SPACE</p><h1>Make your skills <em>visible.</em></h1><p className="muted">Create a clear service listing so people nearby can find and contact you.</p></div>
    <form className="join-card" onSubmit={submit}>
      <Link to="/" className="back-link">← Back to marketplace</Link>
      <h2>Publish a service</h2>
      <p className="muted">Posting as {account.fullName}</p>
      <label>Service title<input required name="title" value={form.title} onChange={update} placeholder="e.g. Home and office cleaning" maxLength="100"/></label>
      <label>Category<input required name="category" value={form.category} onChange={update} placeholder="e.g. Cleaning" maxLength="60"/></label>
      <label>Describe your service<textarea required name="description" value={form.description} onChange={update} placeholder="Explain what you offer and what customers can expect." maxLength="2000" rows="5"/></label>
      <label>Starting price (R)<input required type="number" min="0" step="0.01" name="startingPrice" value={form.startingPrice} onChange={update} placeholder="e.g. 250.00"/></label>
      <label>Service location<input required name="location" value={form.location} onChange={update} placeholder="Suburb or town" maxLength="120"/></label>
      <button className="button button-dark button-full" disabled={saving}>{saving ? "Publishing…" : "Publish service"}</button>
      {message && <div className="notice">{message}</div>}
    </form>
  </main>;
}