import { useEffect, useState } from "react";
import api from "../api/axios";
import Navbar from "../components/Navbar";

// ✅ helper: 24h -> 12h AM/PM (DISPLAY ONLY)
const formatTime12h = (time) => {
  if (!time) return "";
  const [h, m] = time.split(":");
  const date = new Date();
  date.setHours(h);
  date.setMinutes(m);
  return date.toLocaleTimeString("en-IN", {
    hour: "2-digit",
    minute: "2-digit",
    hour12: true,
  });
};

// ✅ helper: yyyy-MM-dd -> dd-MM-yyyy (SEND TO BACKEND)
const formatDateForBackend = (date) => {
  if (!date) return "";
  const [y, m, d] = date.split("-");
  return `${d}-${m}-${y}`;
};

function Transactions() {
  const [transactions, setTransactions] = useState([]);
  const [loading, setLoading] = useState(false);
  const [editingId, setEditingId] = useState(null);

  const [form, setForm] = useState({
    date: "",
    time: "",
    paymentMode: "GOOGLEPAY",
    toWhom: "",
    message: "",
  });

  const [filter, setFilter] = useState({
    start: "",
    end: "",
  });

  // 🔄 Fetch all
  const fetchTransactions = async () => {
    const res = await api.get("/transactions");
    setTransactions(res.data);
  };

  useEffect(() => {
    fetchTransactions();
  }, []);

  // ➕ ADD
  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);

    const payload = {
      ...form,
      date: formatDateForBackend(form.date),
    };

    try {
      await api.post("/transactions", payload);
      resetForm();
      fetchTransactions();
    } catch (err) {
      alert("Failed to add transaction");
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  // ✏️ EDIT
  const handleEdit = (t) => {
    setEditingId(t.id);
    setForm({
      date: t.date.split("-").reverse().join("-"), // dd-MM-yyyy -> yyyy-MM-dd
      time: t.time,
      paymentMode: t.paymentMode,
      toWhom: t.toWhom,
      message: t.message || "",
    });
    window.scrollTo({ top: 0, behavior: "smooth" });
  };

  // 🔄 UPDATE
  const handleUpdate = async (e) => {
    e.preventDefault();
    setLoading(true);

    const payload = {
      ...form,
      date: formatDateForBackend(form.date),
    };

    try {
      await api.put(`/transactions/${editingId}`, payload);
      resetForm();
      fetchTransactions();
    } catch (err) {
      alert("Failed to update transaction");
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  // ❌ DELETE
  const handleDelete = async (id) => {
    if (!window.confirm("Delete this transaction?")) return;
    await api.delete(`/transactions/${id}`);
    fetchTransactions();
  };

  // 🔍 FILTER (already correct format)
  const handleFilter = async () => {
    const res = await api.get(
      `/transactions/filter?start=${filter.start}&end=${filter.end}`
    );
    setTransactions(res.data);
  };

  const resetForm = () => {
    setEditingId(null);
    setForm({
      date: "",
      time: "",
      paymentMode: "GOOGLEPAY",
      toWhom: "",
      message: "",
    });
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 to-indigo-100">
      <Navbar />

      <div className="p-6">
        <h1 className="text-3xl font-bold text-center mb-6">
          💳 Transaction Dashboard
        </h1>

        {/* FORM */}
        <form
          onSubmit={editingId ? handleUpdate : handleSubmit}
          className="bg-white p-6 rounded-xl shadow max-w-xl mx-auto space-y-4"
        >
          <input
            type="date"
            value={form.date}
            onChange={(e) => setForm({ ...form, date: e.target.value })}
            required
            className="border p-2 w-full rounded"
          />

          <input
            type="time"
            value={form.time}
            onChange={(e) => setForm({ ...form, time: e.target.value })}
            required
            className="border p-2 w-full rounded"
          />

          <input
            placeholder="To whom"
            value={form.toWhom}
            onChange={(e) => setForm({ ...form, toWhom: e.target.value })}
            required
            className="border p-2 w-full rounded"
          />

          <textarea
            placeholder="Message"
            value={form.message}
            onChange={(e) => setForm({ ...form, message: e.target.value })}
            className="border p-2 w-full rounded"
          />

          <button
            disabled={loading}
            className="bg-indigo-600 text-white w-full py-2 rounded"
          >
            {loading
              ? "Saving..."
              : editingId
              ? "Update Transaction"
              : "Add Transaction"}
          </button>
        </form>

        {/* LIST */}
        <div className="max-w-3xl mx-auto mt-8 space-y-3">
          {transactions.map((t) => (
            <div key={t.id} className="bg-white p-4 rounded shadow">
              <p className="font-semibold">{t.paymentMode}</p>
              <p>{t.toWhom}</p>
              <p className="text-sm text-gray-600">
                {t.date} • {formatTime12h(t.time)}
              </p>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}

export default Transactions;
