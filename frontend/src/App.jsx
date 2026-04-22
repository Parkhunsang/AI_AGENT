import { useEffect, useState } from "react";

import { generateComponent } from "./api";
import HistoryPanel from "./components/HistoryPanel";
import ResultPanel from "./components/ResultPanel";
import StepList from "./components/StepList";

const initialForm = {
  prompt:
    "\uC774\uBBF8\uC9C0, \uC81C\uBAA9, \uAC00\uACA9\uC774 \uD3EC\uD568\uB41C \uBC18\uC751\uD615 \uC0C1\uD488 \uCE74\uB4DC \uB9AC\uC2A4\uD2B8\uB97C \uB9CC\uB4E4\uC5B4\uC918.",
  styling: "tailwind",
  framework: "react",
};

const HISTORY_KEY = "ai-ui-automation-history";

function createHistoryItem(form, result) {
  return {
    id: `${Date.now()}-${Math.random().toString(36).slice(2, 8)}`,
    prompt: form.prompt,
    styling: form.styling,
    framework: form.framework,
    componentName: result.component_name,
    createdAt: new Date().toLocaleString(),
    result,
  };
}

export default function App() {
  const [form, setForm] = useState(initialForm);
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [history, setHistory] = useState([]);

  useEffect(() => {
    const saved = window.localStorage.getItem(HISTORY_KEY);
    if (!saved) {
      return;
    }

    try {
      setHistory(JSON.parse(saved));
    } catch {
      window.localStorage.removeItem(HISTORY_KEY);
    }
  }, []);

  useEffect(() => {
    window.localStorage.setItem(HISTORY_KEY, JSON.stringify(history));
  }, [history]);

  async function handleSubmit(event) {
    event.preventDefault();
    setLoading(true);
    setError("");

    try {
      const nextResult = await generateComponent(form);
      setResult(nextResult);
      setHistory((current) => [createHistoryItem(form, nextResult), ...current].slice(0, 6));
    } catch (submitError) {
      setError(submitError.message);
    } finally {
      setLoading(false);
    }
  }

  function handleSelectHistory(item) {
    setForm({
      prompt: item.prompt,
      styling: item.styling,
      framework: item.framework,
    });
    setResult(item.result);
    setError("");
  }

  function handleClearHistory() {
    setHistory([]);
    window.localStorage.removeItem(HISTORY_KEY);
  }

  return (
    <main className="min-h-screen bg-[radial-gradient(circle_at_top,rgba(245,158,11,0.18),transparent_30%),linear-gradient(180deg,#0c0a09_0%,#1c1917_100%)] px-4 py-10 text-stone-100">
      <div className="mx-auto grid max-w-7xl gap-8 lg:grid-cols-[1.1fr_0.9fr]">
        <section className="space-y-6">
          <div className="space-y-4">
            <p className="text-sm uppercase tracking-[0.36em] text-amber-300">AI UI Automation</p>
            <h1 className="max-w-3xl text-4xl font-semibold leading-tight sm:text-5xl">
              {
                "\uD37C\uBE14\uB9AC\uC2F1 \uC694\uAD6C\uC0AC\uD56D\uC744 \uC785\uB825\uD558\uBA74 Agent\uAC00 \uB2E8\uACC4\uBCC4\uB85C UI \uCF54\uB4DC\uB97C \uB9CC\uB4E4\uC5B4\uC8FC\uB294 MVP"
              }
            </h1>
            <p className="max-w-2xl text-sm leading-7 text-stone-300 sm:text-base">
              {
                "\uC790\uC5F0\uC5B4\uB85C \uC694\uAD6C\uC0AC\uD56D\uC744 \uC785\uB825\uD558\uBA74 \uBC18\uBCF5\uC801\uC778 UI \uC81C\uC791 \uC791\uC5C5\uC744 \uC790\uB3D9\uD654\uD574\uC90D\uB2C8\uB2E4. \uC694\uAD6C\uC0AC\uD56D \uBD84\uC11D, \uAD6C\uC870 \uC124\uACC4, \uCEF4\uD3EC\uB10C\uD2B8 \uBD84\uB9AC, \uCF54\uB4DC \uC0DD\uC131, \uCF54\uB4DC \uC815\uB9AC\uAE4C\uC9C0 \uD55C \uD750\uB984\uC73C\uB85C \uBCF4\uC5EC\uC90D\uB2C8\uB2E4."
              }
            </p>
          </div>

          <form
            onSubmit={handleSubmit}
            className="space-y-5 rounded-[2rem] border border-white/10 bg-white/5 p-6 backdrop-blur"
          >
            <div>
              <label className="mb-2 block text-sm font-medium text-stone-200">
                {"\uC694\uAD6C\uC0AC\uD56D"}
              </label>
              <textarea
                value={form.prompt}
                onChange={(event) => setForm({ ...form, prompt: event.target.value })}
                className="min-h-40 w-full rounded-2xl border border-white/10 bg-black/20 px-4 py-3 text-sm text-white outline-none transition focus:border-amber-300"
                placeholder={
                  "\uC608: \uC774\uBBF8\uC9C0, \uC81C\uBAA9, \uAC00\uACA9\uC774 \uD3EC\uD568\uB41C \uC0C1\uD488 \uCE74\uB4DC \uB9AC\uC2A4\uD2B8\uB97C \uB9CC\uB4E4\uC5B4\uC918."
                }
              />
            </div>

            <div className="grid gap-4 sm:grid-cols-2">
              <div>
                <label className="mb-2 block text-sm font-medium text-stone-200">
                  {"\uC2A4\uD0C0\uC77C \uBC29\uC2DD"}
                </label>
                <select
                  value={form.styling}
                  onChange={(event) => setForm({ ...form, styling: event.target.value })}
                  className="w-full rounded-2xl border border-white/10 bg-black/20 px-4 py-3 text-sm text-white outline-none focus:border-amber-300"
                >
                  <option value="tailwind">Tailwind</option>
                  <option value="css">CSS</option>
                </select>
              </div>

              <div>
                <label className="mb-2 block text-sm font-medium text-stone-200">
                  {"\uD504\uB808\uC784\uC6CC\uD06C"}
                </label>
                <select
                  value={form.framework}
                  onChange={(event) => setForm({ ...form, framework: event.target.value })}
                  className="w-full rounded-2xl border border-white/10 bg-black/20 px-4 py-3 text-sm text-white outline-none focus:border-amber-300"
                >
                  <option value="react">React</option>
                </select>
              </div>
            </div>

            <button
              type="submit"
              disabled={loading}
              className="inline-flex items-center rounded-full bg-amber-300 px-5 py-3 text-sm font-semibold text-stone-950 transition hover:bg-amber-200 disabled:cursor-not-allowed disabled:opacity-60"
            >
              {loading
                ? "\uC0DD\uC131 \uC911..."
                : "\uCF54\uB4DC \uC0DD\uC131\uD558\uAE30"}
            </button>

            {error ? <p className="text-sm text-red-300">{error}</p> : null}
          </form>

          <StepList steps={result?.steps ?? []} />
          <HistoryPanel items={history} onSelect={handleSelectHistory} onClear={handleClearHistory} />
        </section>

        <section>
          <ResultPanel result={result} />
        </section>
      </div>
    </main>
  );
}
