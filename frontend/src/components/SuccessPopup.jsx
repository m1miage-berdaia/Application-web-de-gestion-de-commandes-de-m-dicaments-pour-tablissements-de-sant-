import { useEffect } from "react";
const SuccessPopup = ({ showSuccessPopup, setShowSuccessPopup, message }) => {
  useEffect(() => {
    if (showSuccessPopup) {
      const timer = setTimeout(() => {
        setShowSuccessPopup(false);
      }, 3000);
      return () => clearTimeout(timer);
    }
  }, [showSuccessPopup]);

  return (
    <div className="fixed top-20 right-2/5 z-50">
      <div
        className={`px-6 py-4 rounded-2xl shadow-2xl border-2 border-green-pigment transform scale-100 animate-in slide-in-from-right-2 fade-in duration-300 max-w-sm`}
      >
        <div className="flex items-center gap-3">
          <p className="font-semibold text-sm leading-tight">✅ {message}</p>
        </div>
      </div>
    </div>
  );
};

export default SuccessPopup;
