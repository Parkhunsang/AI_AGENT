export default function HistoryPanel({ items, onSelect, onClear }) {
  return (
    <div className="rounded-3xl border border-white/10 bg-white/5 p-6 backdrop-blur">
      <div className="flex items-center justify-between gap-3">
        <h2 className="text-lg font-semibold text-white">
          {"\uCD5C\uADFC \uC0DD\uC131 \uB0B4\uC5ED"}
        </h2>
        <button
          type="button"
          onClick={onClear}
          className="rounded-full border border-white/10 px-3 py-2 text-xs font-medium text-stone-300 transition hover:bg-white/5"
        >
          {"\uBE44\uC6B0\uAE30"}
        </button>
      </div>
      {items.length === 0 ? (
        <p className="mt-4 text-sm leading-6 text-stone-400">
          {
            "\uC0DD\uC131\uB41C \uACB0\uACFC\uB294 \uC5EC\uAE30\uC5D0 \uC800\uC7A5\uB418\uBA70, \uB370\uBAA8 \uC911 \uB2E4\uC2DC \uBD88\uB7EC\uC640 \uD655\uC778\uD560 \uC218 \uC788\uC2B5\uB2C8\uB2E4."
          }
        </p>
      ) : (
        <div className="mt-4 space-y-3">
          {items.map((item) => (
            <button
              key={item.id}
              type="button"
              onClick={() => onSelect(item)}
              className="block w-full rounded-2xl border border-white/10 bg-black/20 p-4 text-left transition hover:border-amber-300/30 hover:bg-black/30"
            >
              <div className="flex items-center justify-between gap-3">
                <h3 className="text-sm font-semibold text-white">{item.componentName}</h3>
                <span className="text-xs uppercase tracking-[0.2em] text-stone-400">
                  {item.styling}
                </span>
              </div>
              <p className="mt-2 line-clamp-2 text-sm leading-6 text-stone-300">{item.prompt}</p>
              <p className="mt-2 text-xs text-stone-500">{item.createdAt}</p>
            </button>
          ))}
        </div>
      )}
    </div>
  );
}
