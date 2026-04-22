import { downloadTextFile } from "../utils";

function FileCard({ file }) {
  return (
    <article className="rounded-2xl border border-white/10 bg-black/20 p-4">
      <div className="flex items-center justify-between gap-3">
        <div>
          <h3 className="text-sm font-semibold text-white">{file.filename}</h3>
          <p className="mt-1 text-xs uppercase tracking-[0.2em] text-stone-400">{file.language}</p>
        </div>
        <button
          type="button"
          onClick={() => downloadTextFile(file.filename, file.content)}
          className="rounded-full border border-amber-300/40 px-3 py-2 text-xs font-medium text-amber-200 transition hover:bg-amber-300/10"
        >
          {"\uB2E4\uC6B4\uB85C\uB4DC"}
        </button>
      </div>
      <pre className="mt-4 overflow-x-auto rounded-2xl bg-black/30 p-4 text-sm leading-6 text-stone-200">
        <code>{file.content}</code>
      </pre>
    </article>
  );
}

export default function ResultPanel({ result }) {
  if (!result) {
    return (
      <div className="rounded-3xl border border-dashed border-white/15 bg-white/[0.03] p-8 text-stone-400">
        {
          "\uC694\uAD6C\uC0AC\uD56D\uC744 \uC785\uB825\uD558\uBA74 \uC774\uACF3\uC5D0\uC11C \uC0DD\uC131\uB41C \uCF54\uB4DC\uC640 Agent \uC9C4\uD589 \uB2E8\uACC4\uB97C \uD655\uC778\uD560 \uC218 \uC788\uC2B5\uB2C8\uB2E4."
        }
      </div>
    );
  }

  return (
    <div className="space-y-6">
      {result.mock ? (
        <div className="rounded-3xl border border-amber-300/30 bg-amber-300/10 p-4 text-sm text-amber-100">
          {result.notice || "\uD604\uC7AC\uB294 mock \uC751\uB2F5\uC744 \uD45C\uC2DC \uC911\uC785\uB2C8\uB2E4."}
        </div>
      ) : null}

      <div className="rounded-3xl border border-white/10 bg-white/5 p-6 backdrop-blur">
        <p className="text-sm uppercase tracking-[0.24em] text-amber-300">Summary</p>
        <h2 className="mt-2 text-2xl font-semibold text-white">{result.component_name}</h2>
        <p className="mt-3 text-sm leading-6 text-stone-300">{result.summary}</p>
      </div>

      <div className="rounded-3xl border border-white/10 bg-[#101010] p-6">
        <div className="flex items-center justify-between gap-3">
          <h2 className="text-lg font-semibold text-white">{"\uC0DD\uC131 \uCF54\uB4DC"}</h2>
          <span className="rounded-full bg-emerald-400/10 px-3 py-1 text-xs font-medium text-emerald-300">
            {"\uBC14\uB85C \uC0AC\uC6A9 \uAC00\uB2A5"}
          </span>
        </div>
        <pre className="mt-4 overflow-x-auto rounded-2xl bg-black/30 p-4 text-sm leading-6 text-stone-200">
          <code>{result.code}</code>
        </pre>
      </div>

      <div className="rounded-3xl border border-white/10 bg-white/5 p-6 backdrop-blur">
        <div className="flex items-center justify-between gap-3">
          <h2 className="text-lg font-semibold text-white">{"\uC0DD\uC131 \uD30C\uC77C"}</h2>
          <span className="text-xs uppercase tracking-[0.24em] text-stone-400">
            {`${result.files.length}\uAC1C \uD30C\uC77C`}
          </span>
        </div>
        <div className="mt-4 space-y-4">
          {result.files.map((file) => (
            <FileCard key={file.filename} file={file} />
          ))}
        </div>
      </div>
    </div>
  );
}
