import { useEffect, useState } from "react";
import { Link, Route, Routes, useNavigate } from "react-router-dom";
import api from "./api";
import PublishService from "./PublishService";

function Header() {
  const account = JSON.parse(localStorage.getItem("laborlinkAccount") || "null");
  return <header className="site-header"><Link className="brand" to="/"><span className="brand-mark">L</span> LaborLink</Link><nav><a href="/#services">Explore services</a>{account ? <span className="account-chip">{account.fullName}</span> : <Link className="nav-cta" to="/join">Join LaborLink</Link>}</nav></header>;
}

function Home() {
  const [listings,setListings]=useState([]);
  const [category,setCategory]=useState("");
  const [location,setLocation]=useState("");
  const [notice,setNotice]=useState("");
  const [loading,setLoading]=useState(true);
  const [account]=useState(()=>JSON.parse(localStorage.getItem("laborlinkAccount") || "null"));

  async function loadListings() {
    setLoading(true); setNotice("");
    try {
      const params={};
      if(category.trim()) params.category=category.trim();
      if(location.trim()) params.location=location.trim();
      const response=await api.get("/listings",{params});
      setListings(response.data);
    } catch {
      setNotice("We couldn't reach the marketplace yet. Start the backend and configure the database to load services.");
    } finally { setLoading(false); }
  }

  useEffect(()=>{loadListings();},[]);

  async function requestService(listingId) {
    if(!account || account.role!=="HIRER") {
      setNotice("Create a hirer profile before requesting a service.");
      return;
    }
    const message=window.prompt("Briefly describe the work you need done:");
    if(!message?.trim()) return;
    try {
      await api.post("/job-requests",{listingId,hirerId:account.id,message});
      setNotice("Your service request has been submitted.");
    } catch(error) {
      setNotice(error.response?.data?.detail || "Could not submit the request. Please try again.");
    }
  }

  return <>
    <section className="hero"><div className="hero-copy"><p className="eyebrow">LOCAL SKILLS. REAL OPPORTUNITIES.</p><h1>Find the right help.<br/><em>Put skills to work.</em></h1><p className="hero-text">LaborLink brings local workers and people who need a job done together — simply, clearly and in one place.</p><div className="hero-actions"><Link className="button button-light" to="/join?role=HIRER">Find a worker</Link><Link className="button button-outline" to="/join?role=WORKER">Offer your services</Link></div><div className="hero-note"><span className="status-dot"/> A community marketplace for local services</div></div><div className="hero-art" aria-hidden="true"><div className="art-card art-card-main"><span className="art-icon">✦</span><strong>Skills meet opportunity.</strong><small>Build connections in your community.</small></div><div className="art-card art-card-small"><span>✓</span><div><strong>Made for local work</strong><small>People helping people</small></div></div><div className="art-orbit orbit-one"/><div className="art-orbit orbit-two"/></div></section>
    <main><section className="intro-row" id="services"><div><p className="eyebrow">THE MARKETPLACE</p><h2>Services in your community</h2><p className="muted">Explore services offered by workers and find the right person for the job.</p></div><Link className="text-link" to="/join?role=WORKER">List your service <span>↗</span></Link></section>
    <section className="search-panel"><label>What service do you need?<input value={category} onChange={e=>setCategory(e.target.value)} placeholder="e.g. Plumbing, cleaning, gardening"/></label><label>Where do you need it?<input value={location} onChange={e=>setLocation(e.target.value)} placeholder="Enter suburb or town"/></label><button className="button button-dark" onClick={loadListings}>Search services</button></section>
    {notice&&<div className="notice">{notice}</div>}
    {loading?<p className="muted loading">Loading services…</p>:listings.length?<div className="listing-grid">{listings.map(item=><article className="listing-card" key={item.id}><div className="listing-top"><span className="category-tag">{item.category}</span><span className="listing-symbol">↗</span></div><h3>{item.title}</h3><p>{item.description}</p><div className="listing-meta"><span>⌖ {item.location}</span><span>From R{Number(item.startingPrice).toFixed(2)}</span></div><div className="worker-line"><div className="avatar">{item.workerName?.charAt(0)?.toUpperCase()||"W"}</div><span>{item.workerName}</span></div><button className="button button-card" onClick={()=>requestService(item.id)}>Request this service</button></article>)}</div>:<div className="empty-state"><div className="empty-icon">⌕</div><h3>No services found yet</h3><p>Try another search, or be the first worker to publish a service.</p><Link className="button button-dark" to="/join?role=WORKER">Create a worker profile</Link></div>}</main>
    <section className="bottom-cta"><div><p className="eyebrow">YOUR NEXT OPPORTUNITY STARTS HERE</p><h2>Have a skill? There’s a place for it.</h2><p>Join LaborLink and make your services easier to discover.</p></div><Link className="button button-light" to="/join?role=WORKER">Join as a worker <span>→</span></Link></section>
    <footer><Link className="brand" to="/"><span className="brand-mark">L</span> LaborLink</Link><span>Connecting skills with opportunity.</span><span>© {new Date().getFullYear()} LaborLink</span></footer>
  </>;
}

function Join() {
  const navigate=useNavigate();
  const queryRole=new URLSearchParams(window.location.search).get("role");
  const [role,setRole]=useState(queryRole==="WORKER"?"WORKER":"HIRER");
  const [form,setForm]=useState({fullName:"",email:"",phoneNumber:"",location:""});
  const [message,setMessage]=useState("");
  const [saving,setSaving]=useState(false);
  function update(event){setForm(current=>({...current,[event.target.name]:event.target.value}));}
  async function submit(event) {
    event.preventDefault(); setSaving(true); setMessage("");
    try {
      const response=await api.post("/users",{...form,role});
      localStorage.setItem("laborlinkAccount",JSON.stringify(response.data));
      if(role==="WORKER") navigate("/publish");
      else navigate("/");
    } catch(error) {
      setMessage(error.response?.data?.detail || "We couldn't create your profile. Check your details and try again.");
    } finally {setSaving(false);}
  }
  return <main className="join-layout"><div className="join-aside"><p className="eyebrow">GET STARTED WITH LABORLINK</p><h1>Good work begins with a <em>connection.</em></h1><p>Create a profile to take your first step into the LaborLink community.</p><div className="join-points"><span>✓ Connect locally</span><span>✓ Discover opportunities</span><span>✓ Make your skills visible</span></div></div><form className="join-card" onSubmit={submit}><Link to="/" className="back-link">← Back to marketplace</Link><h2>Create your profile</h2><p className="muted">First, tell us how you want to use LaborLink.</p><div className="role-switch"><button type="button" className={role==="HIRER"?"role-option selected":"role-option"} onClick={()=>setRole("HIRER")}><strong>I need a service</strong><small>I'm looking to hire</small></button><button type="button" className={role==="WORKER"?"role-option selected":"role-option"} onClick={()=>setRole("WORKER")}><strong>I offer services</strong><small>I'm looking for work</small></button></div><label>Full name<input required name="fullName" value={form.fullName} onChange={update} placeholder="Your full name" maxLength="80"/></label><label>Email address<input required type="email" name="email" value={form.email} onChange={update} placeholder="you@example.com" maxLength="160"/></label><label>Phone number<input required name="phoneNumber" value={form.phoneNumber} onChange={update} placeholder="Your contact number" maxLength="40"/></label><label>Location<input name="location" value={form.location} onChange={update} placeholder="Suburb or town" maxLength="120"/></label><button className="button button-dark button-full" disabled={saving}>{saving?"Creating profile…":"Create profile"}</button>{message&&<div className="notice">{message}</div>}<small className="form-footnote">Prototype only: secure sign-in and identity verification have not been implemented yet. Use test details only.</small></form></main>;
}

export default function App() {
  return <div className="app-shell"><Header/><Routes><Route path="/" element={<Home/>}/><Route path="/join" element={<Join/>}/><Route path="/publish" element={<PublishService/>}/></Routes></div>;
}