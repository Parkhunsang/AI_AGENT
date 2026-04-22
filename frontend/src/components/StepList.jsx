export default function StepList({ steps }) {
  return (
    <div className="rounded-3xl border border-white/10 bg-white/5 p-6 backdrop-blur">
      <h2 className="text-lg font-semibold text-white">
        {"Agent \uC9C4\uD589 \uB2E8\uACC4"}
      </h2>
      <div className="mt-4 space-y-4">
        {steps.map((step, index) => (
          <section key={`${step.name}-${index}`} className="rounded-2xl bg-white/5 p-4">
            <p className="text-xs uppercase tracking-[0.24em] text-amber-300">
              {`\uB2E8\uACC4 ${index + 1}`}
            </p>
            <h3 className="mt-1 text-base font-semibold text-white">{step.name}</h3>
            <p className="mt-2 text-sm leading-6 text-stone-300">{step.output}</p>
          </section>
        ))}
      </div>
    </div>
  );
}
